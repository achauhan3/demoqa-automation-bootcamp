package day05_restassured_hybrid.s04_chaining;

import day05_restassured_hybrid.s02_request_spec.BaseApiTest;
import models.AddListOfBooksRequest;
import models.AddListOfBooksRequest.IsbnItem;
import models.UserCredentials;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Request Chaining &amp; Deterministic Teardown
 * Sub-topic: GET Books → POST /BookStore/v1/Books → DELETE /BookStore/v1/Book (Slide 69)
 * DemoQA URL: https://demoqa.com/books (Swagger: https://demoqa.com/swagger/)
 *
 * <p>Watch DemoQA's endpoint &amp; casing quirks:
 * <ul>
 *   <li>Account returns {@code userID} (uppercase {@code ID}); BookStore expects {@code userId} (lowercase {@code d}).</li>
 *   <li>Add uses {@code POST /BookStore/v1/Books} (plural) → 201 Created.</li>
 *   <li>Remove uses {@code DELETE /BookStore/v1/Book} (singular) → 204 No Content.</li>
 * </ul>
 */
public class BookStoreChainingTest extends BaseApiTest {

    private String tempUserId;
    private String tempToken;

    @Test(description = "Chain user creation, token auth, catalog discovery, add book, and delete book")
    public void addAndDeleteBookWithChaining() {
        String user = "qa_chain_" + System.currentTimeMillis();
        UserCredentials creds = new UserCredentials(user, "Demo@1234");

        // 1. Provision temporary user (extract userID — uppercase ID)
        tempUserId = given()
                .spec(reqSpec)
                .body(creds)
        .when()
                .post("/Account/v1/User")
        .then()
                .statusCode(201)
                .extract()
                .path("userID");

        // 2. Generate Bearer token (check both status and token!)
        tempToken = given()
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

        // 3. Dynamically discover first available ISBN from public catalog
        String isbn = given()
                .spec(reqSpec)
        .when()
                .get("/BookStore/v1/Books")
        .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getString("books[0].isbn");
        Assert.assertNotNull(isbn, "Expected non-null ISBN from catalog");

        // 4. POST /BookStore/v1/Books (plural) using typed POJO (userId — lowercase d)
        AddListOfBooksRequest addRequest = new AddListOfBooksRequest(
                tempUserId,
                List.of(new IsbnItem(isbn))
        );
        given()
                .spec(reqSpec)
                .auth().oauth2(tempToken)
                .body(addRequest)
        .when()
                .post("/BookStore/v1/Books")
        .then()
                .statusCode(201)
                .body("books[0].isbn", equalTo(isbn));

        // 5. DELETE /BookStore/v1/Book (singular) → 204 No Content
        Map<String, String> deleteBody = Map.of(
                "isbn", isbn,
                "userId", tempUserId
        );
        given()
                .spec(reqSpec)
                .auth().oauth2(tempToken)
                .body(deleteBody)
        .when()
                .delete("/BookStore/v1/Book")
        .then()
                .statusCode(204);
    }

    @AfterMethod(alwaysRun = true)
    public void cleanupTempUser() {
        // 6. Always delete temporary user to leave zero orphan accounts
        try {
            if (tempUserId != null && tempToken != null) {
                given()
                        .spec(reqSpec)
                        .auth().oauth2(tempToken)
                .when()
                        .delete("/Account/v1/User/{uuid}", tempUserId)
                .then()
                        .statusCode(anyOf(is(200), is(204)));
            } else if (tempUserId != null) {
                System.err.println(
                        "[WARN] User " + tempUserId
                                + " was created but token generation failed; potential orphan account."
                );
            }
        } finally {
            tempUserId = null;
            tempToken = null;
        }
    }
}
