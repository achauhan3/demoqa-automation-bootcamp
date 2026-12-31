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
 * Day 2 | Topic: UI Controls | Sub-topic: Radio Buttons &amp; Checkboxes
 * Slide: #26
 * DemoQA URLs:
 * <ul>
 *   <li>https://demoqa.com/radio-button</li>
 *   <li>https://demoqa.com/checkbox</li>
 * </ul>
 *
 * <p>Bootstrap custom styling visually hides the underlying {@code <input>} elements behind
 * their {@code <label>}. Always click the {@code <label>}, then verify {@code isSelected()}
 * and {@code isEnabled()} on the underlying {@code <input>}.</p>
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

            // --- Part 1: Radio Buttons ---
            driver.get(RADIO_URL);

            WebElement yesLabel = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='yesRadio']")));
            WebElement yesInput = driver.findElement(By.id("yesRadio"));
            WebElement noInput = driver.findElement(By.id("noRadio"));

            System.out.println("Radio #yesRadio enabled: " + yesInput.isEnabled());
            System.out.println("Radio #noRadio enabled (expected false): " + noInput.isEnabled());

            if (yesInput.isEnabled()) {
                js.executeScript("arguments[0].scrollIntoView({block:'center'});", yesLabel);
                yesLabel.click();
            }

            boolean radioSelected = yesInput.isSelected();
            System.out.println("Radio #yesRadio selected after click: " + radioSelected);
            if (!radioSelected) {
                throw new AssertionError("Expected #yesRadio to be selected after clicking label");
            }

            // --- Part 2: Checkbox (DemoQA uses rc-tree with role="checkbox") ---
            driver.get(CHECKBOX_URL);

            By homeCheckboxLocator = By.cssSelector("span.rc-tree-checkbox[aria-label='Select Home']");
            WebElement homeCheckbox = wait.until(
                    ExpectedConditions.elementToBeClickable(homeCheckboxLocator));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", homeCheckbox);
            homeCheckbox.click();

            String ariaChecked = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(homeCheckboxLocator))
                    .getDomAttribute("aria-checked");
            System.out.println("Checkbox 'Select Home' aria-checked: " + ariaChecked);
            if (!"true".equals(ariaChecked)) {
                throw new AssertionError("Expected Select Home aria-checked='true', got: " + ariaChecked);
            }
        } finally {
            driver.quit();
        }
    }
}
