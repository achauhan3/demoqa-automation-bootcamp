package day02_locators_controls_waits.s09_iframes;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: Browser Contexts | Sub-topic: Handling iFrames
 * Slide: #33
 * DemoQA URL: https://demoqa.com/frames
 *
 * WebDriver operates inside the top-level document by default. Switch into an iframe
 * by ID/name, index, or WebElement, and ALWAYS call {@code defaultContent()} to return
 * to the main page before switching to a sibling frame.
 *
 * For nested iframes (https://demoqa.com/nestedframes), use
 * {@code driver.switchTo().parentFrame()} to step up exactly one level.
 */
public class Day2IFrameTest {

    private static final String URL = "https://demoqa.com/frames";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Switch into frame1 and read #sampleHeading
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame1"));
            WebElement heading1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("sampleHeading")));
//            driver.switchTo().frame("frame1"); // alternative: switch by ID/name
            System.out.println("Frame 1: " + heading1.getText());

            // 2. Return to the top-level document before entering a sibling frame
            driver.switchTo().defaultContent();

            // 3. Switch into frame2 and read #sampleHeading
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame2"));
            WebElement heading2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("sampleHeading")));
//            driver.switchTo().frame("frame2"); // alternative: switch by ID/name
            System.out.println("Frame 2: " + heading2.getText());

            // 4. Reset focus back to top-level document
            driver.switchTo().defaultContent();
            System.out.println("Back on main page title: " + driver.getTitle());
        } finally {
            driver.quit();
        }
    }
}
