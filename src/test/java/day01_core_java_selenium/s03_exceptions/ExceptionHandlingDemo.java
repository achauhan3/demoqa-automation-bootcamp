package day01_core_java_selenium.s03_exceptions;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Exception Handling in Selenium
 * Sub-topic: try-catch-finally for NoSuchElementException, TimeoutException,
 *            and ElementClickInterceptedException with safe driver.quit() cleanup
 * Slide(s): 12
 * Target URL: https://demoqa.com/text-box & https://demoqa.com/dynamic-properties
 */
public class ExceptionHandlingDemo {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        // Keep implicit wait at 0 — rely on explicit WebDriverWait only.
        try {
            driver.manage().window().maximize();
            String baseUrl = ConfigReader.get("base.url");

            // 1. NoSuchElementException: locator not present in the DOM at query time
            driver.get(baseUrl + "/text-box");
            try {
                driver.findElement(By.id("doesNotExistInDom"));
            } catch (NoSuchElementException e) {
                System.out.println("[CAUGHT] NoSuchElementException: element not in DOM.");
                System.out.println("  Fix: verify locator in DevTools or wait for async rendering.");
            }

            // 2. TimeoutException: explicit wait expires before condition becomes true
            // On /dynamic-properties, #visibleAfter appears after 5 seconds; waiting 2s triggers TimeoutException.
            driver.get(baseUrl + "/dynamic-properties");
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            try {
                shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
            } catch (TimeoutException e) {
                System.out.println("[CAUGHT] TimeoutException: #visibleAfter not visible within 2s.");
                System.out.println("  Fix: size explicit WebDriverWait appropriately (e.g., 10s).");
            }

            // 3. ElementClickInterceptedException: floating footer ad or sticky header blocks click
            driver.get(baseUrl + "/text-box");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement submitBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("submit")));
            try {
                submitBtn.click();
                System.out.println("[INFO] #submit clicked directly (no ad overlay at this viewport size).");
            } catch (ElementClickInterceptedException e) {
                System.out.println("[CAUGHT] ElementClickInterceptedException: overlay blocked #submit.");
                System.out.println("  Fix: scroll element to center of viewport before clicking.");
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block:'center'});", submitBtn);
                submitBtn.click();
                System.out.println("  [RECOVERED] #submit clicked after scrollIntoView.");
            }
        } finally {
            // Guaranteed cleanup even if an unexpected exception occurs above.
            driver.quit();
            System.out.println("[FINALLY] Browser closed cleanly via driver.quit().");
        }
    }
}
