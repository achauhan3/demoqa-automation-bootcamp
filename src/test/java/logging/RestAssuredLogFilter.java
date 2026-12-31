package logging;

import io.restassured.authentication.AuthenticationScheme;
import io.restassured.authentication.NoAuthScheme;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Pattern;

/**
 * RestAssured {@link Filter} that routes structured HTTP request/response summaries
 * through SLF4J/Logback (Console, {@code target/logs/automation.log}, and TestNG HTML reports).
 *
 * <p>Sensitive data hygiene: {@code Authorization} header values and JSON {@code "password"}
 * fields are masked before logging.</p>
 */
public class RestAssuredLogFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(RestAssuredLogFilter.class);
    private static final Pattern PASSWORD_JSON_PATTERN =
            Pattern.compile("(\"password\"\\s*:\\s*\")[^\"]*(\")", Pattern.CASE_INSENSITIVE);

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext ctx
    ) {
        String method = requestSpec.getMethod();
        String uri = requestSpec.getURI();
        String contentType = requestSpec.getContentType();
        boolean hasAuthHeader = requestSpec.getHeaders().hasHeaderWithName("Authorization");
        AuthenticationScheme authScheme = requestSpec.getAuthenticationScheme();
        String authSummary;
        if (hasAuthHeader) {
            authSummary = "header (masked)";
        } else if (authScheme != null && !(authScheme instanceof NoAuthScheme)) {
            authSummary = authScheme.getClass().getSimpleName() + " (masked)";
        } else {
            authSummary = "none";
        }

        String bodySummary = "";
        Object bodyObj = requestSpec.getBody();
        if (bodyObj != null) {
            String rawBody = bodyObj.toString();
            String masked = PASSWORD_JSON_PATTERN.matcher(rawBody).replaceAll("$1***$2");
            bodySummary = " | body=" + truncate(masked, 220);
        }

        log.info("API REQ -> {} {} | contentType={} | auth={}{}",
                method,
                uri,
                (contentType != null ? contentType : "none"),
                authSummary,
                bodySummary);

        Response response = ctx.next(requestSpec, responseSpec);

        String respBodySummary = "";
        if (response.getStatusCode() >= 400 && response.getBody() != null) {
            String errorText = truncate(response.getBody().asString().replaceAll("\\s+", " "), 240);
            if (!errorText.isBlank()) {
                respBodySummary = " | errorBody=" + errorText;
            }
        }

        log.info("API RES <- {} ({} ms) | {} {} | contentType={}{}",
                response.getStatusLine(),
                response.getTime(),
                method,
                uri,
                response.getContentType(),
                respBodySummary);

        return response;
    }

    private String truncate(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength) + "...";
    }
}
