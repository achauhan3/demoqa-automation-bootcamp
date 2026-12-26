package day02_locators_controls_waits.s03_dropdowns;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: UI Controls | Sub-topic: Automating Native &lt;select&gt; Dropdowns
 * Slide: #25
 * DemoQA URL: https://demoqa.com/select-menu
 *
 * Demonstrates Selenium's Select helper with all three selection strategies:
 * selectByVisibleText, selectByValue, and selectByIndex.
 *
 * IMPORTANT: Selenium's Select class works ONLY on native HTML &lt;select&gt; elements.
 * Modern React/Angular custom dropdowns built with &lt;div&gt; tags throw
 * org.openqa.selenium.support.ui.UnexpectedTagNameException if wrapped in Select;
 * handle those with standard click() + locator sequences instead.
 */
public class Day2DropdownTest {

    private static final String URL = "https://demoqa.com/select-menu";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement dropdown = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("oldSelectMenu")));

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", dropdown);

            Select select = new Select(dropdown);

            // 1. Select by visible label text
            select.selectByVisibleText("Purple");
            System.out.println("After selectByVisibleText('Purple'): "
                    + select.getFirstSelectedOption().getText());

            // 2. Select by HTML option value attribute ("6" corresponds to White on DemoQA)
            select.selectByValue("6");
            System.out.println("After selectByValue('6'): "
                    + select.getFirstSelectedOption().getText());

            // 3. Select by 0-based index (index 2 corresponds to Green on DemoQA)
            select.selectByIndex(2);
            System.out.println("Selected: " + select.getFirstSelectedOption().getText());
        } finally {
            driver.quit();
        }
    }
}
