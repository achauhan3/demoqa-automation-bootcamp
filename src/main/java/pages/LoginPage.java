package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Page Object Encapsulation (LoginPage)
 * Slide #(s): 46
 * Target URL: https://demoqa.com/login
 *
 * <p>Encapsulates DemoQA Login page locators and user actions.
 * By design, Page Objects contain NO TestNG {@code Assert} calls — tests decide what to verify.
 */
public class LoginPage extends BasePage {

    private final By userNameInput = By.id("userName");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login");
    private final By errorMessage = By.id("name");
    private final By loggedInUserValue = By.id("userName-value");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /** Navigates to the DemoQA Login page using {@code base.url} from config.properties. */
    public void open() {
        String url = ConfigReader.get("base.url") + "/login";
        log.info("Opening LoginPage: {}", url);
        driver.get(url);
    }

    /** Enters credentials and clicks the Login button. */
    public void loginAs(String user, String pass) {
        log.info("Submitting login for user='{}' (password masked)", user);
        typeText(userNameInput, user);
        typeText(passwordInput, pass);
        scrollAndClick(loginButton);
    }

    /** Explicitly waits for the error banner ({@code #name}) and returns its text. */
    public String getErrorText() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
        log.info("Read login error banner: '{}'", text);
        return text;
    }

    /** Explicitly waits for the profile username ({@code #userName-value}) and returns its text. */
    public String getLoggedInUserName() {
        String user = wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUserValue)).getText();
        log.info("Read logged-in profile username: '{}'", user);
        return user;
    }
}
