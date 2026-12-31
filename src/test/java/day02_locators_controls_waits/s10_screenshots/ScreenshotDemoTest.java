package day02_locators_controls_waits.s10_screenshots;

import java.io.IOException;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ScreenshotHelper;

/**
 * Day 2 | Topic: Screenshots | Sub-topic: Capturing Evidence with ScreenshotHelper
 * Slide: #34
 * DemoQA URL: https://demoqa.com/text-box
 *
 * Calls {@link ScreenshotHelper#capture(WebDriver, String)} to persist a viewport
 * screenshot to {@code target/screenshots/demoqa-step.png}.
 */
public class ScreenshotDemoTest {

    private static final String URL = "https://demoqa.com/text-box";

    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName")));

            Path savedPath = ScreenshotHelper.capture(driver, "demoqa-step");
            System.out.println("Screenshot saved to: " + savedPath.toAbsolutePath());

            // Scroll to the page footer and capture a second viewport screenshot
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement footer = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("footer")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", footer);
            Path savedPath2 = ScreenshotHelper.capture(driver, "demoqa-step-footer");
            System.out.println("Screenshot saved to: " + savedPath2.toAbsolutePath());



        } finally {
            driver.quit();
        }
    }
}
