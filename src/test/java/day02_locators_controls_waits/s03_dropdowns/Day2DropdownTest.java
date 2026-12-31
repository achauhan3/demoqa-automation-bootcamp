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
 * <p>Demonstrates Selenium's {@link Select} helper on both native {@code <select>} elements
 * present on DemoQA:
 * <ul>
 *   <li>Single-select {@code #oldSelectMenu} ({@code selectByVisibleText}, {@code selectByValue}, {@code selectByIndex})</li>
 *   <li>Multi-select {@code #cars} ({@code isMultiple()}, selecting multiple options)</li>
 * </ul>
 *
 * <p>IMPORTANT: Selenium's {@code Select} works ONLY on native HTML {@code <select>} elements.
 * Modern React/Angular custom dropdowns built with {@code <div>} tags throw
 * {@code org.openqa.selenium.support.ui.UnexpectedTagNameException}.</p>
 */
public class Day2DropdownTest {

    private static final String URL = "https://demoqa.com/select-menu";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // --- Part 1: Single-select native <select id="oldSelectMenu"> ---
            WebElement oldSelect = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("oldSelectMenu")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", oldSelect);

            Select select = new Select(oldSelect);

            select.selectByVisibleText("Purple");
            String first = select.getFirstSelectedOption().getText();
            System.out.println("After selectByVisibleText('Purple'): " + first);
            if (!"Purple".equals(first)) {
                throw new AssertionError("Expected Purple, got: " + first);
            }

            select.selectByValue("6"); // value="6" -> White
            String second = select.getFirstSelectedOption().getText();
            System.out.println("After selectByValue('6'): " + second);
            if (!"White".equals(second)) {
                throw new AssertionError("Expected White, got: " + second);
            }

            select.selectByIndex(2); // index 2 -> Green
            String third = select.getFirstSelectedOption().getText();
            System.out.println("Selected: " + third);
            if (!"Green".equals(third)) {
                throw new AssertionError("Expected Green, got: " + third);
            }

            // --- Part 2: Multi-select native <select multiple id="cars"> ---
            WebElement carsSelect = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("cars")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", carsSelect);

            Select multiSelect = new Select(carsSelect);
            System.out.println("#cars isMultiple: " + multiSelect.isMultiple());
            if (multiSelect.isMultiple()) {
                multiSelect.selectByVisibleText("Volvo");
                multiSelect.selectByVisibleText("Audi");
                System.out.println("Multi-selected count: " + multiSelect.getAllSelectedOptions().size());
            }
        } finally {
            driver.quit();
        }
    }
}
