package day02_locators_controls_waits.s02_xpath;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: Locators | Sub-topic: Dynamic XPath Functions & Axes
 * Slide: #24
 * DemoQA URL: https://demoqa.com/text-box
 *
 * Demonstrates text(), contains(), following-sibling::, and ancestor:: axes
 * against DemoQA's real Bootstrap col-md-3 / col-md-9 wrapper DOM.
 *
 * Avoid brittle index XPaths like (//input)[7] — anchor to stable labels/attributes instead.
 */
public class DynamicXPathAxesDemo {

    private static final String URL = "https://demoqa.com/text-box";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Axis: parent:: + following-sibling:: (label lives in col-md-3, input in col-md-9)
            WebElement fullNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//label[text()='Full Name']/parent::div/following-sibling::div/input")));
            fullNameInput.sendKeys("Grace Hopper");
            System.out.println("Located input via following-sibling id: " + fullNameInput.getDomAttribute("id"));

            // 2. Attribute contains(): partial attribute match (DemoQA placeholder is "name@example.com")
            WebElement emailInput = driver.findElement(
                    By.xpath("//input[contains(@placeholder, 'example')]"));
            emailInput.sendKeys("grace@demoqa.com");

            // 3. Axis: ancestor:: (navigate upward from input to enclosing form)
            WebElement enclosingForm = driver.findElement(
                    By.xpath("//input[@id='userName']/ancestor::form"));
            System.out.println("Enclosing form id: " + enclosingForm.getDomAttribute("id"));

            // 4. Exact text() match for the Submit button
            WebElement submitButton = driver.findElement(By.xpath("//button[text()='Submit']"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", submitButton);
            // DemoQA's <footer> can still overlap #submit on shorter viewports; fall back to JS click if needed
            try {
                submitButton.click();
            } catch (org.openqa.selenium.ElementClickInterceptedException e) {
                js.executeScript("arguments[0].click();", submitButton);
            }

            WebElement output = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("output")));
            System.out.println("Form output:\n" + output.getText());
        } finally {
            driver.quit();
        }
    }
}
