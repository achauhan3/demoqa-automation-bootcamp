package day03_testng_pom.s06_lab;

import factory.DriverFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger log = LoggerFactory.getLogger(Day3TextBoxTest.class);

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

        String actualName = page.getOutputName();
        String actualEmail = page.getOutputEmail();
        log.info("Asserting output | expectedName='{}' actualName='{}' | expectedEmail='{}' actualEmail='{}'",
                name, actualName, email, actualEmail);

        Assert.assertTrue(
                actualName.contains(name),
                "Expected #name output to contain '" + name + "', got: " + actualName
        );
        Assert.assertTrue(
                actualEmail.contains(email),
                "Expected #email output to contain '" + email + "', got: " + actualEmail
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
