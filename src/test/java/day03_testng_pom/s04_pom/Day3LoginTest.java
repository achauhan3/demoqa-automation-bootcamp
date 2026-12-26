package day03_testng_pom.s04_pom;

import factory.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Clean TestNG POM Test (Day3LoginTest)
 * Slide #(s): 47
 * Target URL: https://demoqa.com/login
 *
 * <p>Notice ZERO {@code By} locators or raw Selenium waits appear here — all DOM interaction
 * is delegated to {@link LoginPage}, while assertions stay exclusively in the test class.
 */
public class Day3LoginTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
    }

    @Test
    public void invalidLoginShowsError() {
        LoginPage page = new LoginPage(DriverFactory.getDriver());
        page.open();
        page.loginAs("wrongUser", "WrongPass!");

        Assert.assertTrue(
                page.getErrorText().contains("Invalid username or password"),
                "Expected error message for invalid credentials"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
