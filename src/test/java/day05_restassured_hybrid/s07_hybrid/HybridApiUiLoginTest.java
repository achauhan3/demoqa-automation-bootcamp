package day05_restassured_hybrid.s07_hybrid;

import day05_restassured_hybrid.s02_request_spec.BaseApiTest;
import factory.DriverFactory;
import models.UserCredentials;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Hybrid UI + API Testing
 * Sub-topic: 3-Stage Architecture — API Setup, Selenium Verification, API Cleanup (Slide 72)
 * DemoQA URL: https://demoqa.com/login (Swagger: https://demoqa.com/swagger/)
 *
 * <p>Provisioning users via HTTP instead of the UI registration screen cuts setup time
 * dramatically and removes flaky CAPTCHA/registration UI dependencies.
 */
public class HybridApiUiLoginTest extends BaseApiTest {

    private String provisionedUserId;
    private UserCredentials provisionedCreds;
    private String authToken;

    @Test(description = "Stage 1: API provision user + token; Stage 2: Selenium LoginPage verification")
    public void loginWithApiProvisionedUser() {
        String username = "qa_hybrid_" + System.currentTimeMillis();
        String password = "Demo@1234";
        provisionedCreds = new UserCredentials(username, password);

        // Stage 1: Provision fresh account via API (<300ms)
        provisionedUserId = given()
                .spec(reqSpec)
                .body(provisionedCreds)
        .when()
                .post("/Account/v1/User")
        .then()
                .statusCode(201)
                .body("userID", notNullValue())
                .extract()
                .path("userID");

        authToken = given()
                .spec(reqSpec)
                .body(provisionedCreds)
        .when()
                .post("/Account/v1/GenerateToken")
        .then()
                .statusCode(200)
                .body("status", equalTo("Success"))
                .body("token", notNullValue())
                .extract()
                .path("token");

        // Stage 2: Verify login in Chrome via LoginPage POM (#userName-value)
        DriverFactory.initDriver();
        WebDriver driver = DriverFactory.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.loginAs(username, password);

        Assert.assertEquals(
                loginPage.getLoggedInUserName(),
                username,
                "Profile #userName-value should match API-provisioned username"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void teardownDriverAndUser() {
        // Stage 3: Always quit browser and delete the temporary API user (accepting 200 or 204)
        try {
            DriverFactory.quitDriver();
        } finally {
            try {
                if (provisionedUserId != null && authToken != null && provisionedCreds != null) {
                    // DemoQA UI login calls /GenerateToken internally, invalidating the Stage 1 Bearer token.
                    String freshToken = given()
                            .spec(reqSpec)
                            .body(provisionedCreds)
                    .when()
                            .post("/Account/v1/GenerateToken")
                    .then()
                            .statusCode(200)
                            .body("status", equalTo("Success"))
                            .body("token", notNullValue())
                            .extract()
                            .path("token");

                    given()
                            .spec(reqSpec)
                            .auth().oauth2(freshToken)
                    .when()
                            .delete("/Account/v1/User/{uuid}", provisionedUserId)
                    .then()
                            .statusCode(anyOf(is(200), is(204)));
                } else if (provisionedUserId != null) {
                    System.err.println(
                            "[WARN] User " + provisionedUserId
                                    + " was created but token generation failed; potential orphan account."
                    );
                }
            } finally {
                provisionedUserId = null;
                provisionedCreds = null;
                authToken = null;
            }
        }
    }
}
