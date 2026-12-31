package stepdefs;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import pages.LoginPage;

/**
 * Day 4: Cucumber BDD &amp; CI/CD
 * Topic: Step Definitions &amp; Page Object Model Integration
 * Sub-topic: Code Step 19 — Reusing LoginPage in LoginSteps
 * Slide: 55
 * DemoQA URL: https://demoqa.com/login
 *
 * <p>Zero {@code By} locators live here — all browser interactions stay encapsulated
 * in {@link LoginPage}, and {@code @Before}/{@code @After} live strictly in {@link Hooks}.</p>
 */
public class LoginSteps {

    private static final Logger log = LoggerFactory.getLogger(LoginSteps.class);

    private LoginPage loginPage() {
        return new LoginPage(DriverFactory.getDriver());
    }

    @Given("the user is on the DemoQA login page")
    public void openLogin() {
        log.info("Step: Given the user is on the DemoQA login page");
        loginPage().open();
    }

    @When("the user logs in with {string} and {string}")
    public void login(String user, String pass) {
        log.info("Step: When the user logs in with user='{}' (password masked)", user);
        loginPage().loginAs(user, pass);
    }

    @Then("the login error {string} should be visible")
    public void verifyError(String expected) {
        String actualError = loginPage().getErrorText();
        log.info("Step: Then asserting error contains expected='{}' | actual='{}'", expected, actualError);
        Assert.assertTrue(
                actualError.contains(expected),
                "Expected error message to contain [" + expected + "] but was [" + actualError + "]"
        );
    }
}
