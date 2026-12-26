package day05_restassured_hybrid.s05_auth_patterns;

import config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.authentication.PreemptiveBasicAuthScheme;
import io.restassured.authentication.PreemptiveOAuth2HeaderScheme;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Authentication Patterns in RestAssured
 * Sub-topic: Bearer OAuth2, Preemptive Basic Auth &amp; API Key Headers (Slide 70)
 * DemoQA Swagger: https://demoqa.com/swagger/
 *
 * <p>Educational reference demonstrating how {@link RequestSpecification} configures
 * common authentication schemes offline using {@link SpecificationQuerier} so this test
 * passes reliably in CI without hitting external hosts or committing live secrets.
 * Always load real tokens/passwords from environment variables via {@code System.getenv(...)}.
 */
public class AuthPatternsDemoTest {

    @Test(description = "Configure Bearer Token via oauth2() and explicit Authorization header")
    public void configureBearerTokenAuth() {
        String envToken = System.getenv("DEMOQA_API_TOKEN");
        String token = (envToken != null && !envToken.isBlank()) ? envToken : "sample-jwt-token";

        // Option A: RestAssured OAuth2 helper -> sends "Authorization: Bearer <token>"
        RequestSpecification oauth2Spec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("base.url"))
                .setAuth(RestAssured.oauth2(token))
                .build();

        QueryableRequestSpecification queriedOAuth2 = SpecificationQuerier.query(oauth2Spec);
        Assert.assertTrue(
                queriedOAuth2.getAuthenticationScheme() instanceof PreemptiveOAuth2HeaderScheme,
                "Expected PreemptiveOAuth2HeaderScheme to be configured on RequestSpecification"
        );
        Assert.assertEquals(
                ((PreemptiveOAuth2HeaderScheme) queriedOAuth2.getAuthenticationScheme()).getAccessToken(),
                token
        );

        // Option B: Explicit Authorization header
        RequestSpecification headerSpec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("base.url"))
                .addHeader("Authorization", "Bearer " + token)
                .build();

        QueryableRequestSpecification queriedHeader = SpecificationQuerier.query(headerSpec);
        Assert.assertEquals(
                queriedHeader.getHeaders().getValue("Authorization"),
                "Bearer " + token
        );
    }

    @Test(description = "Configure Preemptive Basic Auth to send credentials on initial request")
    public void configurePreemptiveBasicAuth() {
        String envUser = System.getenv("BASIC_AUTH_USER");
        String user = (envUser != null && !envUser.isBlank()) ? envUser : "demoUser";
        String envPass = System.getenv("BASIC_AUTH_PASS");
        String pass = (envPass != null && !envPass.isBlank()) ? envPass : "demoPass";

        // Preemptive Basic sends "Authorization: Basic <base64>" immediately (avoids 401 challenge)
        RequestSpecification basicAuthSpec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("base.url"))
                .setAuth(RestAssured.preemptive().basic(user, pass))
                .build();

        QueryableRequestSpecification queried = SpecificationQuerier.query(basicAuthSpec);
        Assert.assertTrue(
                queried.getAuthenticationScheme() instanceof PreemptiveBasicAuthScheme,
                "Expected PreemptiveBasicAuthScheme to be configured"
        );

        PreemptiveBasicAuthScheme scheme = (PreemptiveBasicAuthScheme) queried.getAuthenticationScheme();
        Assert.assertEquals(scheme.getUserName(), user);
        Assert.assertEquals(scheme.getPassword(), pass);
    }

    @Test(description = "Configure custom API Key header from env var with ConfigReader fallback")
    public void configureApiKeyHeader() {
        String envApiKey = System.getenv("API_KEY");
        String apiKey = (envApiKey != null && !envApiKey.isBlank())
                ? envApiKey
                : ConfigReader.get("api.key");

        Assert.assertNotNull(apiKey, "API key must be provided via env var or config.properties");
        RequestSpecification apiKeySpec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("base.url"))
                .addHeader("X-API-Key", apiKey)
                .build();

        QueryableRequestSpecification queried = SpecificationQuerier.query(apiKeySpec);
        Assert.assertEquals(queried.getHeaders().getValue("X-API-Key"), apiKey);
    }
}
