package day01_core_java_selenium.s07_textbox;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.TestDataHelper;

import java.time.Duration;
import java.util.Map;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Automating DemoQA Text Box
 * Sub-topic: Filling form from TestDataHelper, scrolling #submit past footer ad, printing #output
 * Slide(s): 17
 * Target URL: https://demoqa.com/text-box
 */
public class Day1TextBoxTest {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(ConfigReader.get("base.url") + "/text-box");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Map<String, String> user = TestDataHelper.getTextBoxUser();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName")))
                    .sendKeys(user.get("name"));
            driver.findElement(By.id("userEmail")).sendKeys(user.get("email"));
            driver.findElement(By.id("currentAddress")).sendKeys(user.get("currentAddr"));
            // permanentAddress is left for the Day 1 Student Lab (Slide 19 — s09_lab/Day1TextBoxLab.java)

            WebElement submit = driver.findElement(By.id("submit"));
            // Scroll to center of viewport to clear DemoQA's fixed footer ad banner and sticky headers.
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", submit);
            submit.click();

            WebElement output = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("output")));
            System.out.println("=== Submitted Output ===");
            System.out.println(output.getText());
        } finally {
            driver.quit();
        }
    }
}
