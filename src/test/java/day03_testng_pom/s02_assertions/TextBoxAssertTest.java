package day03_testng_pom.s02_assertions;

import config.ConfigReader;
import factory.DriverFactory;
import java.time.Duration;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.TestDataHelper;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Hard Assert vs. SoftAssert on DemoQA Text Box
 * Slide #(s): 40
 * Target URL: https://demoqa.com/text-box
 *
 * <p>Demonstrates the difference between:
 * <ul>
 *   <li>Hard {@link Assert}: stops execution immediately on the first mismatch (ideal for blockers).</li>
 *   <li>{@link SoftAssert}: collects all assertion mismatches and reports them together when
 *       {@link SoftAssert#assertAll()} is called (omitting {@code assertAll()} causes silent false passes!).</li>
 * </ul>
 */


// how to run this test: mvn test -Dtest=day03_testng_pom.s02_assertions.TextBoxAssertTest
    // where to check the reports: target/surefire-reports/index.html

    // I am not able to see the assertion values in the report, but I can see the screenshot of the failed test in the target/screenshots/screenshots folder
    // what can I do to see the assertion values in the report?


public class TextBoxAssertTest {

    private static final Logger log = LoggerFactory.getLogger(TextBoxAssertTest.class);

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
    }

    @Test
    public void verifyTextBoxWithHardAndSoftAssertions() {
        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Map<String, String> user = TestDataHelper.getTextBoxUser();

        String name = user.get("name");
        String email = user.get("email");
        String currentAddr = user.get("currentAddr");
        String permanentAddr = user.get("permanentAddr");

        String url = ConfigReader.get("base.url") + "/text-box";
        log.info("Opening {}", url);
        driver.get(url);

        // Hard Assert: stops test immediately if the wrong page loaded.
        // Note: DemoQA's current HTML <title> is "demosite" (previously "DEMOQA").
        String actualTitle = driver.getTitle();
        log.info("Checking page title | expected='demosite' | actual='{}'", actualTitle);
        Reporter.log("Verifying page title is 'demosite' (hard assert)...");
        Assert.assertEquals(actualTitle, "demosite", "Unexpected page title on DemoQA");
        Reporter.log("Page title verified successfully.");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName"))).sendKeys(name);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("currentAddress")).sendKeys(currentAddr);
        driver.findElement(By.id("permanentAddress")).sendKeys(permanentAddr);

        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", submitBtn);
        submitBtn.click();

        String outputName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#output #name"))).getText();
        String outputEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#output #email"))).getText();

        // Soft Assert: checks ALL fields before failing the test.
        // Log expected vs actual values so they appear directly in HTML reports & automation.log.
        SoftAssert soft = new SoftAssert();
        log.info("SoftAssert name | expected contains='{}' | actual='{}'", name, outputName);
        Reporter.log("Verifying name in output | expected contains='" + name + "' | actual='" + outputName + "'");
        soft.assertTrue(outputName.contains(name),
                "Name mismatch — expected to contain '" + name + "', actual: '" + outputName + "'");

        log.info("SoftAssert email | expected contains='{}' | actual='{}'", email, outputEmail);
        Reporter.log("Verifying email in output | expected contains='" + email + "' | actual='" + outputEmail + "'");
        soft.assertTrue(outputEmail.contains(email),
                "Email mismatch — expected to contain '" + email + "', actual: '" + outputEmail + "'");
        soft.assertAll(); // REQUIRED — omitting this hides all collected failures!
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
