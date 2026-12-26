package day05_restassured_hybrid.s01_get_books;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: First RestAssured Test (given-when-then)
 * Sub-topic: GET /BookStore/v1/Books (Slide 65)
 * DemoQA URL: https://demoqa.com/books (Swagger: https://demoqa.com/swagger/)
 */
public class Day5BooksApiTest {

    @Test(description = "Verify GET /BookStore/v1/Books returns HTTP 200 with non-empty catalog")
    public void getBooksReturns200() {
        given()
                .baseUri("https://demoqa.com")
        .when()
                .get("/BookStore/v1/Books")
        .then()
                .statusCode(200)
                .body("books.size()", greaterThan(0))
                .body("books[0].isbn", notNullValue());
    }
}
