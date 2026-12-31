package pages;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Student Lab — TextBoxPage Object
 * Slide #(s): 49
 * Target URL: https://demoqa.com/text-box
 *
 * <p>Encapsulates the DemoQA Text Box form locators and actions.
 * By design, Page Objects contain NO TestNG {@code Assert} calls — tests decide what to verify.
 */
public class TextBoxPage extends BasePage {

    private final By userNameInput = By.id("userName");
    private final By userEmailInput = By.id("userEmail");
    private final By currentAddressInput = By.id("currentAddress");
    private final By permanentAddressInput = By.id("permanentAddress");
    private final By submitButton = By.id("submit");
    private final By outputBox = By.id("output");
    private final By outputName = By.cssSelector("#output #name");
    private final By outputEmail = By.cssSelector("#output #email");

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    /** Navigates to the DemoQA Text Box page using {@code base.url} from config.properties. */
    public void open() {
        String url = ConfigReader.get("base.url") + "/text-box";
        log.info("Opening TextBoxPage: {}", url);
        driver.get(url);
    }

    /** Fills all four fields in the Text Box form without submitting. */
    public void fillForm(String name, String email, String currentAddr, String permanentAddr) {
        log.info("Filling TextBox form for name='{}', email='{}'", name, email);
        typeText(userNameInput, name);
        typeText(userEmailInput, email);
        typeText(currentAddressInput, currentAddr);
        typeText(permanentAddressInput, permanentAddr);
    }

    /** Scrolls to and clicks the Submit button safely. */
    public void submit() {
        log.info("Submitting TextBox form");
        scrollAndClick(submitButton);
    }

    /** Explicitly waits for the output container ({@code #output}) and returns its full text. */
    public String getOutputText() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(outputBox)).getText();
        log.info("Read TextBox #output block ({} chars)", text.length());
        return text;
    }

    /** Explicitly waits for the rendered name line ({@code #name} inside {@code #output}). */
    public String getOutputName() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(outputName)).getText();
        log.info("Read TextBox output name: '{}'", text);
        return text;
    }

    /** Explicitly waits for the rendered email line ({@code #email} inside {@code #output}). */
    public String getOutputEmail() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(outputEmail)).getText();
        log.info("Read TextBox output email: '{}'", text);
        return text;
    }
}
