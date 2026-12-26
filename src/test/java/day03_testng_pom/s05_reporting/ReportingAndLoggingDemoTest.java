package day03_testng_pom.s05_reporting;

import factory.DriverFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: TestNG Reports &amp; Structured Logging (SLF4J + Reporter.log)
 * Slide #(s): 48
 * Target URL: https://demoqa.com/login
 *
 * <p>Contrasts structured, thread-safe logging ({@link Logger} backed by Logback configured in
 * {@code src/test/resources/logback-test.xml}) and {@link Reporter#log(String)} against raw
 * {@code System.out.println}. After execution, inspect:
 * <ul>
 *   <li>{@code target/surefire-reports/emailable-report.html}</li>
 *   <li>{@code target/surefire-reports/index.html}</li>
 * </ul>
 */
public class ReportingAndLoggingDemoTest {

    private static final Logger log = LoggerFactory.getLogger(ReportingAndLoggingDemoTest.class);

    @BeforeMethod
    public void setUp() {
        log.info("Initializing ChromeDriver on thread [{}]", Thread.currentThread().getName());
        DriverFactory.initDriver();
    }

    @Test
    public void logStepsToConsoleAndHtmlReport() {
        // Avoid System.out.println — lacks timestamps, thread names, and log levels.
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        log.info("Step 1: Opening DemoQA Login page");
        Reporter.log("Step 1: Opened DemoQA Login page");
        loginPage.open();

        log.info("Step 2: Submitting invalid credentials to verify error banner");
        Reporter.log("Step 2: Submitted invalid credentials (wrongUser / WrongPass!)");
        loginPage.loginAs("wrongUser", "WrongPass!");

        String actualError = loginPage.getErrorText();
        log.info("Step 3: Captured error banner text: {}", actualError);
        Reporter.log("Step 3: Captured error banner -> " + actualError);

        if (!actualError.contains("Invalid username or password")) {
            log.warn("Unexpected error text returned by DemoQA: {}", actualError);
        }

        Assert.assertTrue(
                actualError.contains("Invalid username or password"),
                "Expected invalid login message in #name banner"
        );
        log.info("Verification passed — inspect target/surefire-reports/emailable-report.html");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        log.info("Quitting browser and clearing ThreadLocal on thread [{}]",
                Thread.currentThread().getName());
        DriverFactory.quitDriver();
    }
}
