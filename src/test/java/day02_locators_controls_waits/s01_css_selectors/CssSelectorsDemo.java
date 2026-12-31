package day02_locators_controls_waits.s01_css_selectors;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: Locators | Sub-topic: Mastering CSS Selectors
 * Slide: #23
 * DemoQA URL: https://demoqa.com/text-box
 *
 * Demonstrates core CSS selector patterns: ID matching, class matching,
 * attribute equality, substring matchers (*= and ^=), and direct descendant (>).
 */
public class CssSelectorsDemo {

    private static final String URL = "https://demoqa.com/text-box";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. ID matching: tag#id
            WebElement fullNameById = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#userName")));
            System.out.println("input#userName placeholder: " + fullNameById.getDomAttribute("placeholder"));

            // 2. Class matching: tag.className
            WebElement submitByClass = driver.findElement(By.cssSelector("button.btn-primary"));
            System.out.println("button.btn-primary text: " + submitByClass.getText());

            // 3. Attribute selector: tag[attr='value']
            WebElement fullNameByAttr = driver.findElement(By.cssSelector("input[placeholder='Full Name']"));
            fullNameByAttr.sendKeys("Ada Lovelace");

            // 4. Substring contains (*=): tag[attr*='partial']
            int userIdInputs = driver.findElements(By.cssSelector("input[id*='user']")).size();
            System.out.println("Matches for input[id*='user']: " + userIdInputs);

            // 5. Direct descendant (>): parent > child > grandchild
            WebElement emailInput = driver.findElement(By.cssSelector("input#userEmail"));
            emailInput.sendKeys("ada@demoqa.com");

            WebElement directDescendant = driver.findElement(
                    By.cssSelector("div#userName-wrapper > div > input"));
            System.out.println("Direct descendant value: " + directDescendant.getDomProperty("value"));

            // 6. Substring starts-with (^=): tag[attr^='prefix']
            WebElement submitByPrefix = driver.findElement(By.cssSelector("button[id^='sub']"));
            if(submitByPrefix.isDisplayed()) {
                System.out.println("Found submit button by prefix: " + submitByPrefix.getText());
            }
            if(submitByPrefix.isEnabled()) {
                System.out.println("Submit button is enabled and ready to click.");
            }

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", submitByPrefix);
            // DemoQA's <footer> can still overlap #submit on shorter viewports; fall back to JS click if needed
            try {
                submitByPrefix.click();
            } catch (org.openqa.selenium.ElementClickInterceptedException e) {
                js.executeScript("arguments[0].click();", submitByPrefix);
            }

            WebElement outputName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div#output p#name")));
            System.out.println("Submitted output: " + outputName.getText());
        } finally {
            driver.quit();
        }
    }
}
