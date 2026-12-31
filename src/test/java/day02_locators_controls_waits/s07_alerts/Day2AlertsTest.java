package day02_locators_controls_waits.s07_alerts;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: Browser Contexts &amp; Interactions
 * Sub-topic: Handling JavaScript Alerts &amp; Actions API
 * Slide: #31
 * DemoQA URLs: https://demoqa.com/alerts, https://demoqa.com/droppable, https://demoqa.com/buttons
 *
 * <p>Uses explicit {@link WebDriverWait} and {@link ExpectedConditions} everywhere (zero {@code Thread.sleep()}).
 * Watch out for DemoQA's exact button ID typo: {@code #promtButton}.</p>
 */
public class Day2AlertsTest {

    private static final String ALERTS_URL = "https://demoqa.com/alerts";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            driver.get(ALERTS_URL);

            // --- Part 1: Prompt alert (#promtButton — exact DemoQA typo!) ---
            WebElement promptButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("promtButton")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", promptButton);
            promptButton.click();

            Alert promptAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Prompt alert text: " + promptAlert.getText());
            promptAlert.sendKeys("Automation Student");
            promptAlert.accept();

            WebElement promptResult = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("promptResult")));
            System.out.println("Prompt result: " + promptResult.getText());

            // --- Part 2: Delayed 5-second timer alert ---
            WebElement timerBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("timerAlertButton")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", timerBtn);
            timerBtn.click();

            Alert timerAlert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("Timer alert text: " + timerAlert.getText());
            timerAlert.accept();

            // --- Part 3: Bonus Actions API (Double & Right Click on /buttons) ---
            Actions actions = new Actions(driver);

            driver.get("https://demoqa.com/buttons");
            WebElement doubleBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("doubleClickBtn")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", doubleBtn);
            actions.doubleClick(doubleBtn).perform();
            String dblMsg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("doubleClickMessage"))).getText();
            System.out.println("Double click message: " + dblMsg);

            WebElement rightBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("rightClickBtn")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", rightBtn);
            actions.contextClick(rightBtn).perform();
            String rightMsg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("rightClickMessage"))).getText();
            System.out.println("Right click message: " + rightMsg);
        } finally {
            driver.quit();
        }
    }
}
