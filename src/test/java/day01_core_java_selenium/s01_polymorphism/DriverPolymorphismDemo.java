package day01_core_java_selenium.s01_polymorphism;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
// import org.openqa.selenium.edge.EdgeDriver;
// import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Core Java OOP — Runtime Polymorphism
 * Sub-topic: Programming to the WebDriver interface
 * Slide(s): 9
 * Target URL: https://demoqa.com/text-box
 */
public class DriverPolymorphismDemo {

    public static void main(String[] args) {
        // 1. Program to the Interface (universal browser contract).
        // Selenium 4.6+ includes Selenium Manager — no System.setProperty needed.
        WebDriver driver = new ChromeDriver();
        // Swap browser with ZERO changes to the test logic below:
        // WebDriver driver = new EdgeDriver();
        // WebDriver driver = new FirefoxDriver();

        // 2. Identical WebDriver contract calls work on every browser engine.
        try {
            driver.manage().window().maximize();
            driver.get("https://demoqa.com/text-box");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement userNameInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("userName")));
            userNameInput.sendKeys("Automation Student");

            System.out.println("Browser : " + driver.getClass().getSimpleName());
            System.out.println("Title   : " + driver.getTitle());
            System.out.println("Typed   : " + userNameInput.getDomProperty("value"));
        } finally {
            // 3. Always terminate the session and chromedriver process.
            driver.quit();
        }
    }
}
