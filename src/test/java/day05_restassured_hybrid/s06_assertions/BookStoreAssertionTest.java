package day05_restassured_hybrid.s06_assertions;

import day05_restassured_hybrid.s02_request_spec.BaseApiTest;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.lessThan;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Response Time &amp; Hamcrest Body Assertions
 * Sub-topic: Content-Type, SLA Latency &amp; Collection Matchers (Slide 71)
 * DemoQA URL: https://demoqa.com/books (Swagger: https://demoqa.com/swagger/)
 */
public class BookStoreAssertionTest extends BaseApiTest {

    @Test(description = "Validate status code, JSON content type, SLA latency, and Hamcrest collection matchers")
    public void verifyBooksCatalogContractAndSla() {
        given()
                .spec(reqSpec)
        .when()
                .get("/BookStore/v1/Books")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                // Strict classroom target is 3000L ms; relaxed to 5000L ms buffer for public demoqa.com latency.
                .time(lessThan(5000L))
                .body("books.size()", greaterThan(0))
                .body("books.title", hasItem("Git Pocket Guide"))
                .body("books.pages", everyItem(greaterThan(0)));
    }
}
