package day02_locators_controls_waits.s07_alerts;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: Browser Contexts | Sub-topic: Handling JavaScript Alerts
 * Slide: #31
 * DemoQA URL: https://demoqa.com/alerts
 *
 * JavaScript alerts freeze browser execution until handled via Selenium's Alert API.
 * Always watch out for DemoQA's exact button ID typo: {@code #promtButton} (missing second 'p').
 * Always wait with {@code ExpectedConditions.alertIsPresent()} for delayed alerts such as
 * {@code #timerAlertButton} (which fires after 5 seconds).
 */
public class Day2AlertsTest {

    private static final String URL = "https://demoqa.com/alerts";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // --- Part 1: Prompt alert (#promtButton — exact DemoQA typo!) ---
            WebElement promptButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("promtButton")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", promptButton);
            promptButton.click();

            Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Prompt alert text: " + promptAlert.getText());
            promptAlert.sendKeys("Automation Student");
            promptAlert.accept(); // Use dismiss() to click Cancel on prompt/confirm alerts

            WebElement promptResult = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("promptResult")));
            System.out.println("Prompt result: " + promptResult.getText());

            // --- Part 2: Delayed 5-second timer alert (#timerAlertButton) ---
            WebElement timerAlertButton = driver.findElement(By.id("timerAlertButton"));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", timerAlertButton);
            timerAlertButton.click();

            Alert timerAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Timer alert text: " + timerAlert.getText());
            timerAlert.accept();
        } finally {
            driver.quit();
        }
    }
}
