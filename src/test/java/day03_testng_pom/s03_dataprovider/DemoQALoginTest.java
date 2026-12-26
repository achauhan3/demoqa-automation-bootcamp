package day03_testng_pom.s03_dataprovider;

import config.ConfigReader;
import factory.DriverFactory;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Data-Driven Testing with @DataProvider
 * Slide #(s): 41
 * Target URL: https://demoqa.com/login
 *
 * <p><strong>Note on positive login row:</strong> DemoQA does not ship a pre-seeded public
 * user account. By default this provider runs two safe negative rows so {@code mvn test}
 * passes reliably out of the box. To exercise the valid-login branch live, register a user
 * on {@code https://demoqa.com/login} (or via Day 5 API {@code POST /Account/v1/User}) and
 * set environment variables {@code DEMOQA_USER} and {@code DEMOQA_PASS}.
 */
public class DemoQALoginTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
    }

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String envUser = System.getenv("DEMOQA_USER");
        String envPass = System.getenv("DEMOQA_PASS");

        if (envUser != null && !envUser.isBlank() && envPass != null && !envPass.isBlank()) {
            return new Object[][] {
                    { envUser, envPass, true },
                    { "invalidUser", "WrongPass!", false }
            };
        }

        // Safe default negative/demo rows when DEMOQA_USER / DEMOQA_PASS are not configured.
        return new Object[][] {
                { "invalidUser", "WrongPass!", false },
                { "ghost_user", "BadPass@123", false }
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyDemoQALogin(String user, String pass, boolean expectedValid) {
        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get(ConfigReader.get("base.url") + "/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName"))).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(pass);

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", loginBtn);
        loginBtn.click();

        // Wait until DemoQA either redirects to /profile or displays the #name error banner.
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("profile"),
                ExpectedConditions.visibilityOfElementLocated(By.id("name"))
        ));

        if (expectedValid) {
            Assert.assertTrue(driver.getCurrentUrl().contains("profile"),
                    "Expected redirect to /profile for valid user");
            String displayedUser = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("userName-value"))).getText();
            Assert.assertEquals(displayedUser, user, "Profile username mismatch");
        } else {
            String errorText = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("name"))).getText();
            Assert.assertTrue(errorText.contains("Invalid username or password"),
                    "Expected invalid credentials error, got: " + errorText);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
