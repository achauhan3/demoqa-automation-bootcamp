package models;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Jackson POJO Serialization &amp; Deserialization
 * Sub-topic: Account Credentials Payload (Slide 67)
 * DemoQA Swagger: https://demoqa.com/swagger/
 *
 * <p>Used as the request body for {@code POST /Account/v1/User} and
 * {@code POST /Account/v1/GenerateToken}. Jackson requires the no-arg
 * constructor plus getters and setters for round-trip serialization.
 */
public class UserCredentials {

    private String userName;
    private String password;

    /** No-argument constructor required by Jackson for deserialization. */
    public UserCredentials() {
    }

    /**
     * Creates a credentials payload matching DemoQA's Account API schema.
     *
     * @param userName unique username (e.g., {@code "qa_" + System.currentTimeMillis()})
     * @param password password meeting DemoQA rules: min 8 chars, 1 upper, 1 lower, 1 digit, 1 special
     */
    public UserCredentials(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "UserCredentials{userName='" + userName + "', password='***'}";
    }
}
