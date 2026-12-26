package day01_core_java_selenium.s09_lab;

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
 * Topic: Hands-On Student Lab Solution
 * Sub-topic: Automate all 4 DemoQA Text Box fields, print #name & #email, verify output
 * Slide(s): 19
 * Target URL: https://demoqa.com/text-box
 */
public class Day1TextBoxLab {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(ConfigReader.get("base.url") + "/text-box");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Load test data (includes permanentAddr)
            Map<String, String> user = TestDataHelper.getTextBoxUser();
            String expectedName = user.get("name");

            // 2. Complete all 4 form fields
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName")))
                    .sendKeys(expectedName);
            driver.findElement(By.id("userEmail")).sendKeys(user.get("email"));
            driver.findElement(By.id("currentAddress")).sendKeys(user.get("currentAddr"));
            driver.findElement(By.id("permanentAddress")).sendKeys(user.get("permanentAddr"));

            // Scroll #submit clear of DemoQA's fixed footer ad banner before clicking
            WebElement submit = driver.findElement(By.id("submit"));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", submit);
            submit.click();

            // 3. Wait for #output container and print #name and #email
            WebElement outputElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("output")));

            String outputName = driver.findElement(By.id("name")).getText();
            String outputEmail = driver.findElement(By.id("email")).getText();
            String output = outputElement.getText();

            System.out.println("Output #name  : " + outputName);
            System.out.println("Output #email : " + outputEmail);

            // 4. Challenge verification: confirm expected name is present and log PASS/FAIL
            if (output.contains(expectedName)) {
                System.out.println("TEST STATUS: PASS — Output contains \"" + expectedName + "\"");
            } else {
                System.err.println("TEST STATUS: FAIL — Expected \"" + expectedName + "\" in output:\n" + output);
                throw new AssertionError("Expected output to contain '" + expectedName + "', but got: " + output);
            }
        } finally {
            driver.quit();
        }
    }
}
