package day02_locators_controls_waits.s11_lab;

import java.io.IOException;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ScreenshotHelper;

/**
 * Day 2 | Topic: Hands-On Student Lab | Sub-topic: Controls, Alerts, Frames & Screenshots
 * Slide: #35
 * DemoQA URLs:
 *   - Task 1: https://demoqa.com/dynamic-properties
 *   - Task 2: https://demoqa.com/alerts
 *   - Task 3: https://demoqa.com/frames
 *   - Task 4: target/screenshots/day2-lab.png
 *
 * Complete reference solution for the 15-minute Day 2 lab exercise.
 */
public class Day2ControlsLab {

    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // Task 1: /dynamic-properties — wait for #visibleAfter using WebDriverWait
            driver.get("https://demoqa.com/dynamic-properties");
            WebElement visibleAfter = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
            System.out.println("Task 1 - Visible button: " + visibleAfter.getText());

            // Task 2: /alerts — scroll to #timerAlertButton (5s delay), wait for alert & accept
            driver.get("https://demoqa.com/alerts");
            WebElement timerAlertBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("timerAlertButton")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", timerAlertBtn);
            timerAlertBtn.click();

            Alert timerAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Task 2 - Timer alert text: " + timerAlert.getText());
            timerAlert.accept();

            // Task 3: /frames — switch to frame2 and print #sampleHeading
            driver.get("https://demoqa.com/frames");
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("frame2"));
            WebElement frame2Heading = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("sampleHeading")));
            System.out.println("Task 3 - Frame 2 heading: " + frame2Heading.getText());
            driver.switchTo().defaultContent();

            // Task 4: Capture screenshot to target/screenshots/day2-lab.png
            Path screenshotPath = ScreenshotHelper.capture(driver, "day2-lab");
            System.out.println("Task 4 - Screenshot saved to: " + screenshotPath.toAbsolutePath());
        } finally {
            driver.quit();
        }
    }
}
