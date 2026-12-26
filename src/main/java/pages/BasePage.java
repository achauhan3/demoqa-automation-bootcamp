package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Shared Page Object Helpers (BasePage)
 * Slide #(s): 45
 * Target URL: https://demoqa.com/
 *
 * <p>Base class for all Page Objects. Centralizes explicit waits (keeping implicit wait at 0),
 * safe centered scrolling before clicking (to avoid DemoQA's footer ad banner intercepting
 * clicks), and reliable text entry.
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Waits until the element is clickable, scrolls it to the center of the viewport
     * (preventing interception by DemoQA's fixed footer ad banner), and clicks it.
     */
    protected void scrollAndClick(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element);
        element.click();
    }

    /**
     * Waits until the input is visible, clears any existing value, and types {@code text}.
     */
    protected void typeText(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
}
