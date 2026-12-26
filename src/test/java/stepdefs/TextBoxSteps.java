package stepdefs;

import factory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.TextBoxPage;

/**
 * Day 4: Cucumber BDD &amp; CI/CD
 * Topic: Student Lab — Cucumber Test Flow
 * Sub-topic: Reusing TextBoxPage in TextBoxSteps
 * Slide: 61
 * DemoQA URL: https://demoqa.com/text-box
 *
 * <p>Zero {@code By} locators live here — delegates all UI actions and reads
 * directly to {@link TextBoxPage}.</p>
 */
public class TextBoxSteps {

    private TextBoxPage textBoxPage() {
        return new TextBoxPage(DriverFactory.getDriver());
    }

    @Given("the user is on the DemoQA text box page")
    public void openTextBoxPage() {
        textBoxPage().open();
    }

    @When("the user fills in {string}, {string}, {string}, and {string}")
    public void fillTextBoxForm(String name, String email, String currentAddr, String permanentAddr) {
        textBoxPage().fillForm(name, email, currentAddr, permanentAddr);
    }

    @And("the user submits the text box form")
    public void submitTextBoxForm() {
        textBoxPage().submit();
    }

    @Then("the text box output name should contain {string}")
    public void verifyOutputName(String expectedName) {
        String actualName = textBoxPage().getOutputName();
        Assert.assertTrue(
                actualName.contains(expectedName),
                "Expected output name to contain [" + expectedName + "] but was [" + actualName + "]"
        );
    }

    @And("the text box output email should contain {string}")
    public void verifyOutputEmail(String expectedEmail) {
        String actualEmail = textBoxPage().getOutputEmail();
        Assert.assertTrue(
                actualEmail.contains(expectedEmail),
                "Expected output email to contain [" + expectedEmail + "] but was [" + actualEmail + "]"
        );
    }
}
