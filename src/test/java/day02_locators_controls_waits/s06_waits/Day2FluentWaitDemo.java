package day02_locators_controls_waits.s06_waits;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

/**
 * Day 2 | Topic: Synchronization & Waits | Sub-topic: Fluent Wait
 * Slide: #29
 * DemoQA URL: https://demoqa.com/dynamic-properties
 *
 * GOLDEN RULE: Keep Implicit Wait at 0s (do NOT call timeouts().implicitlyWait(...)).
 * Mixing Implicit Wait with Explicit/Fluent Wait triggers unpredictable timeout
 * multiplication (Selenium applies the implicit delay inside every polling cycle)
 * and masks real test failures. Use targeted WebDriverWait or FluentWait instead.
 */
public class Day2FluentWaitDemo {

    private static final String URL = "https://demoqa.com/dynamic-properties";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);
            long start = System.currentTimeMillis();

            // Custom polling every 250ms up to 10s, ignoring transient DOM exceptions
            Wait<WebDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(10))
                    .pollingEvery(Duration.ofMillis(250))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            WebElement visibleBtn = wait.until(d -> {
                WebElement el = d.findElement(By.id("visibleAfter"));
                return el.isDisplayed() ? el : null;
            });

            System.out.println("FluentWait found: " + visibleBtn.getText() + " (elapsed "
                    + (System.currentTimeMillis() - start) + " ms)");
        } finally {
            driver.quit();
        }
    }
}
