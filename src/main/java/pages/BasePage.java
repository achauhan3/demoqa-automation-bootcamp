package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

    protected final Logger log = LoggerFactory.getLogger(getClass());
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
        log.info("Scrolling to and clicking {}", locator);
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        try {
            element.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            log.warn("Standard click intercepted on {} — retrying via JavaScript click", locator);
            js.executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Waits until the input is visible, clears any existing value, and types {@code text}.
     */
    protected void typeText(By locator, String text) {
        boolean isSensitive = locator.toString().toLowerCase().contains("password");
        log.info("Typing into {} -> {}", locator, isSensitive ? "*** (masked)" : text);
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
}
