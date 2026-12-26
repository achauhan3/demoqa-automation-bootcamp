package day05_restassured_hybrid.s08_lab;

import day05_restassured_hybrid.s02_request_spec.BaseApiTest;
import factory.DriverFactory;
import io.restassured.path.json.JsonPath;
import models.AddListOfBooksRequest;
import models.AddListOfBooksRequest.IsbnItem;
import models.UserCredentials;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.time.Duration;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Hands-On Student Lab Solution
 * Sub-topic: Book Store CRUD + Hybrid UI Profile Verification (Slide 73)
 * DemoQA URL: https://demoqa.com/books &amp; https://demoqa.com/login
 *
 * <p>End-to-end flow:
 * <ol>
 *   <li>Create user ({@code POST /Account/v1/User}) &amp; Bearer token ({@code POST /Account/v1/GenerateToken}).</li>
 *   <li>Discover {@code books[0].isbn} and {@code books[0].title} dynamically from {@code GET /BookStore/v1/Books}.</li>
 *   <li>Add the book via {@code POST /BookStore/v1/Books} (plural, {@code userId} lowercase {@code d}).</li>
 *   <li>Assert ownership via {@code GET /Account/v1/User/{UUID}} with Bearer auth.</li>
 *   <li>Bonus UI check: log in via {@link LoginPage}, explicitly wait for {@code /profile} and the book link.</li>
 *   <li>Teardown: quit WebDriver and delete the temp user via {@code DELETE /Account/v1/User/{UUID}}.</li>
 * </ol>
 */
public class Day5HybridLabTest extends BaseApiTest {

    private String userId;
    private UserCredentials userCreds;
    private String authToken;

    @Test(description = "Lab: API CRUD book seeding + Bearer GET check + Selenium Profile UI verification")
    public void seedBookViaApiAndVerifyInUiProfile() {
        String username = "qa_lab_" + System.currentTimeMillis();
        String password = "Demo@1234";
        userCreds = new UserCredentials(username, password);

        // Step 1: Create fresh user & generate Bearer token
        userId = given()
                .spec(reqSpec)
                .body(userCreds)
        .when()
                .post("/Account/v1/User")
        .then()
                .statusCode(201)
                .body("userID", notNullValue())
                .extract()
                .path("userID");

        authToken = given()
                .spec(reqSpec)
                .body(userCreds)
        .when()
                .post("/Account/v1/GenerateToken")
        .then()
                .statusCode(200)
                .body("status", equalTo("Success"))
                .body("token", notNullValue())
                .extract()
                .path("token");

        // Step 2: Dynamically fetch first book's ISBN and title from catalog
        JsonPath catalogJson = given()
                .spec(reqSpec)
        .when()
                .get("/BookStore/v1/Books")
        .then()
                .statusCode(200)
                .extract()
                .jsonPath();

        String bookIsbn = catalogJson.getString("books[0].isbn");
        String bookTitle = catalogJson.getString("books[0].title");
        Assert.assertNotNull(bookIsbn, "Catalog must return a non-null ISBN for books[0]");
        Assert.assertNotNull(bookTitle, "Catalog must return a non-null title for books[0]");

        // Step 3: Add book to user's collection via POST /BookStore/v1/Books (plural)
        AddListOfBooksRequest addRequest = new AddListOfBooksRequest(
                userId,
                List.of(new IsbnItem(bookIsbn))
        );
        given()
                .spec(reqSpec)
                .auth().oauth2(authToken)
                .body(addRequest)
        .when()
                .post("/BookStore/v1/Books")
        .then()
                .statusCode(201)
                .body("books[0].isbn", equalTo(bookIsbn));

        // Step 4: Verify book appears on user profile via GET /Account/v1/User/{UUID} (Bearer Auth required)
        given()
                .spec(reqSpec)
                .auth().oauth2(authToken)
        .when()
                .get("/Account/v1/User/{uuid}", userId)
        .then()
                .statusCode(200)
                .body("books.isbn", hasItem(bookIsbn))
                .body("books.title", hasItem(bookTitle));

        // Step 5 (Bonus UI Check): Log in via Selenium and verify the book renders on /profile
        DriverFactory.initDriver();
        WebDriver driver = DriverFactory.getDriver();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.loginAs(username, password);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("/profile"));

        Assert.assertEquals(loginPage.getLoggedInUserName(), username);
        Assert.assertNotNull(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(bookTitle))),
                "Expected seeded book '" + bookTitle + "' to appear in Profile UI"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupBrowserAndUser() {
        // Step 6: Always quit browser and remove temporary user (accepting 200 or 204)
        try {
            DriverFactory.quitDriver();
        } finally {
            try {
                if (userId != null && authToken != null && userCreds != null) {
                    // DemoQA UI login calls /GenerateToken internally, invalidating the Step 1 Bearer token.
                    String freshToken = given()
                            .spec(reqSpec)
                            .body(userCreds)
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
                            .delete("/Account/v1/User/{uuid}", userId)
                    .then()
                            .statusCode(anyOf(is(200), is(204)));
                } else if (userId != null) {
                    System.err.println(
                            "[WARN] User " + userId
                                    + " was created but token generation failed; potential orphan account."
                    );
                }
            } finally {
                userId = null;
                userCreds = null;
                authToken = null;
            }
        }
    }
}
