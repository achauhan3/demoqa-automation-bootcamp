package day03_testng_pom.s06_lab;

import factory.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.TextBoxPage;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Student Lab Solution — Data-Driven TextBoxPage Test
 * Slide #(s): 49
 * Target URL: https://demoqa.com/text-box
 *
 * <p>Combines {@link DriverFactory}, {@link TextBoxPage}, and {@link DataProvider} with two
 * distinct users. Contains ZERO {@code By} locators and runs in parallel with
 * {@code Day3LoginTest} when executed via {@code mvn test -Ptestng-suite}.
 */
public class Day3TextBoxTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
    }

    @DataProvider(name = "users")
    public Object[][] users() {
        return new Object[][] {
                { "Aarav Sharma", "aarav.sharma@example.com", "Pune, MH", "Hinjawadi Phase 2" },
                { "Diya Nair", "diya.nair@example.com", "Mumbai, MH", "Andheri West" }
        };
    }

    @Test(dataProvider = "users")
    public void submitTextBox(String name, String email, String currentAddr, String permanentAddr) {
        TextBoxPage page = new TextBoxPage(DriverFactory.getDriver());
        page.open();
        page.fillForm(name, email, currentAddr, permanentAddr);
        page.submit();

        Assert.assertTrue(
                page.getOutputName().contains(name),
                "Expected #name output to contain '" + name + "', got: " + page.getOutputName()
        );
        Assert.assertTrue(
                page.getOutputEmail().contains(email),
                "Expected #email output to contain '" + email + "', got: " + page.getOutputEmail()
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
