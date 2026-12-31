package day05_restassured_hybrid.s03_pojo_auth;

import day05_restassured_hybrid.s02_request_spec.BaseApiTest;
import models.UserCredentials;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: POJO Serialization, User Creation &amp; Token Generation
 * Sub-topic: POST /Account/v1/User &amp; /Account/v1/GenerateToken (Slides 67–68)
 * DemoQA Swagger: https://demoqa.com/swagger/
 *
 * <p>DemoQA API rules to remember:
 * <ul>
 *   <li>Password: min 8 chars, 1 upper, 1 lower, 1 digit, 1 special (e.g., {@code Demo@1234}).</li>
 *   <li>Bad password returns HTTP 400 (code {@code 1300}); duplicate user returns HTTP 406.</li>
 *   <li>{@code POST /Account/v1/User} returns {@code userID} (uppercase {@code ID}).</li>
 *   <li>{@code POST /Account/v1/GenerateToken} ALWAYS returns HTTP 200 even on wrong password
 *       (with {@code status: "Failed"} and {@code token: null}) — always assert both!</li>
 * </ul>
 */
public class AccountAuthTest extends BaseApiTest {

    private String createdUserId;
    private String authToken;

    @Test(description = "Create a unique user via POJO, generate Bearer token, and validate response")
    public void createUserAndToken() {
        String user = "qa_" + System.currentTimeMillis();
        UserCredentials creds = new UserCredentials(user, "Demo@1234");
        log.info("Creating temporary DemoQA user '{}'", user);

        createdUserId = given()
                .spec(reqSpec)
                .body(creds)
        .when()
                .post("/Account/v1/User")
        .then()
                .statusCode(201)
                .body("userID", notNullValue())
                .body("username", equalTo(user))
                .extract()
                .path("userID");
        log.info("Created userID={}", createdUserId);

        // DemoQA returns HTTP 200 even on bad password (status: "Failed", token: null).
        authToken = given()
                .spec(reqSpec)
                .body(creds)
        .when()
                .post("/Account/v1/GenerateToken")
        .then()
                .statusCode(200)
                .body("status", equalTo("Success"))
                .body("token", notNullValue())
                .extract()
                .path("token");
        log.info("Bearer token generated successfully (masked) for userID={}", createdUserId);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupUser() {
        try {
            if (createdUserId != null && authToken != null) {
                log.info("Cleaning up temporary userID={}", createdUserId);
                given()
                        .spec(reqSpec)
                        .auth().oauth2(authToken)
                .when()
                        .delete("/Account/v1/User/{uuid}", createdUserId)
                .then()
                        .statusCode(anyOf(is(200), is(204)));
                log.info("Deleted temporary userID={}", createdUserId);
            } else if (createdUserId != null) {
                log.warn("User {} was created but token generation failed; potential orphan account.",
                        createdUserId);
            }
        } finally {
            createdUserId = null;
            authToken = null;
        }
    }
}
