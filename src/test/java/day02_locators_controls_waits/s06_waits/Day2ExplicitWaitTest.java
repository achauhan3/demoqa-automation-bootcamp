package day02_locators_controls_waits.s06_waits;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: Synchronization & Waits | Sub-topic: Explicit Wait (WebDriverWait)
 * Slide: #30
 * DemoQA URL: https://demoqa.com/dynamic-properties
 *
 * Both #enableAfter and #visibleAfter take 5 seconds to become ready on DemoQA.
 * WebDriverWait polls every 500ms by default and resumes the instant the condition
 * succeeds — zero Thread.sleep() calls and implicit wait left at 0 seconds.
 */
public class Day2ExplicitWaitTest {

    private static final String URL = "https://demoqa.com/dynamic-properties";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);
            long start = System.currentTimeMillis();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Wait until #enableAfter becomes enabled and clickable
            WebElement enableBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", enableBtn);
            enableBtn.click();
            System.out.println("Clicked #enableAfter after "
                    + (System.currentTimeMillis() - start) + " ms");

            // 2. Wait until #visibleAfter is attached to the DOM and visible
            WebElement visibleBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
            System.out.println("Appeared: " + visibleBtn.getText() + " (elapsed "
                    + (System.currentTimeMillis() - start) + " ms)");
        } finally {
            driver.quit();
        }
    }
}
