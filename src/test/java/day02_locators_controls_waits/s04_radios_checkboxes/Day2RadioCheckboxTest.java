package day02_locators_controls_waits.s04_radios_checkboxes;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: UI Controls | Sub-topic: Radio Buttons & Checkboxes
 * Slide: #26
 * DemoQA URLs:
 *   - https://demoqa.com/radio-button
 *   - https://demoqa.com/checkbox
 *
 * Bootstrap custom styling visually hides the underlying &lt;input&gt; elements behind their
 * &lt;label&gt;. Clicking #yesRadio directly throws ElementClickInterceptedException.
 * Always click the &lt;label&gt;, then verify isSelected() on the underlying &lt;input&gt;.
 */
public class Day2RadioCheckboxTest {

    private static final String RADIO_URL = "https://demoqa.com/radio-button";
    private static final String CHECKBOX_URL = "https://demoqa.com/checkbox";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // --- Part 1: Radio Button ---
            driver.get(RADIO_URL);

            // Input #yesRadio is hidden; click its <label> instead
            WebElement yesLabel = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='yesRadio']")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", yesLabel);
            yesLabel.click();

            // Verify selection state on the underlying <input>
            boolean radioSelected = driver.findElement(By.id("yesRadio")).isSelected();
            System.out.println("Radio #yesRadio selected: " + radioSelected);

            // --- Part 2: Checkbox ---
            driver.get(CHECKBOX_URL);

            // Click the Home checkbox <label>
            WebElement homeLabel = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='tree-node-home']")));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", homeLabel);
            homeLabel.click();

            // Verify selection state on the underlying <input id='tree-node-home'>
            boolean checkboxSelected = driver.findElement(By.id("tree-node-home")).isSelected();
            System.out.println("Checkbox #tree-node-home selected: " + checkboxSelected);
        } finally {
            driver.quit();
        }
    }
}
