package models;

import java.util.List;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Request Chaining &amp; POJO Payloads
 * Sub-topic: Add Books Request Body (Slide 69)
 * DemoQA Swagger: https://demoqa.com/swagger/
 *
 * <p>Request payload for {@code POST /BookStore/v1/Books} (plural).
 * Watch DemoQA casing: Account endpoints return {@code userID} (uppercase {@code ID}),
 * whereas BookStore endpoints expect {@code userId} (lowercase {@code d}).
 */
public class AddListOfBooksRequest {

    private String userId;
    private List<IsbnItem> collectionOfIsbns;

    /** No-argument constructor required by Jackson for deserialization. */
    public AddListOfBooksRequest() {
    }

    public AddListOfBooksRequest(String userId, List<IsbnItem> collectionOfIsbns) {
        this.userId = userId;
        this.collectionOfIsbns = collectionOfIsbns;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<IsbnItem> getCollectionOfIsbns() {
        return collectionOfIsbns;
    }

    public void setCollectionOfIsbns(List<IsbnItem> collectionOfIsbns) {
        this.collectionOfIsbns = collectionOfIsbns;
    }

    /** Nested ISBN entry matching {@code {"isbn": "..."}} in {@code collectionOfIsbns}. */
    public static class IsbnItem {

        private String isbn;

        /** No-argument constructor required by Jackson for deserialization. */
        public IsbnItem() {
        }

        public IsbnItem(String isbn) {
            this.isbn = isbn;
        }

        public String getIsbn() {
            return isbn;
        }

        public void setIsbn(String isbn) {
            this.isbn = isbn;
        }
    }
}
