package day02_locators_controls_waits.s08_windows;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: Browser Contexts | Sub-topic: Multiple Windows & Tabs
 * Slide: #32
 * DemoQA URL: https://demoqa.com/browser-windows
 *
 * Demonstrates capturing the parent window handle, waiting for the child window,
 * iterating {@code Set<String> getWindowHandles()}, reading child DOM content,
 * closing the child window, and explicitly switching back to the parent handle
 * (omitting the switch back causes {@code NoSuchWindowException} on the next command).
 */
public class BrowserWindowsTest {

    private static final String URL = "https://demoqa.com/browser-windows";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Store parent window handle before opening a child window
            String parent = driver.getWindowHandle();

            WebElement windowButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("windowButton")));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", windowButton);
            windowButton.click();

            // 2. Wait until both parent and child windows exist
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            // 3. Iterate handles (order is not guaranteed) and switch to the child
            Set<String> handles = driver.getWindowHandles();
            for (String handle : handles) {
                if (!handle.equals(parent)) {
                    driver.switchTo().window(handle);
                    WebElement heading = wait.until(
                            ExpectedConditions.visibilityOfElementLocated(By.id("sampleHeading")));
                    System.out.println("Child window heading: " + heading.getText());
                    driver.close();
                }
            }

            // 4. Mandatory: closing the child does NOT restore focus automatically
            driver.switchTo().window(parent);
            System.out.println("Returned to parent title: " + driver.getTitle());
        } finally {
            driver.quit();
        }
    }
}
