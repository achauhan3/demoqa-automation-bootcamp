package day02_locators_controls_waits.s05_webtables;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: UI Controls | Sub-topic: Reading Dynamic Web Tables
 * Slide: #27
 * DemoQA URL: https://demoqa.com/webtables
 *
 * DemoQA renders its table with React-Table divs instead of HTML &lt;table&gt;/&lt;tr&gt;/&lt;td&gt;:
 * rows use {@code div.rt-tr-group} and individual cells use {@code div.rt-td}.
 * Empty placeholder rows exist in the grid, so always filter with {@code !text.isEmpty()}.
 */
public class Day2WebTableTest {

    private static final String URL = "https://demoqa.com/webtables";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.rt-tr-group")));

            List<WebElement> rows = driver.findElements(By.cssSelector("div.rt-tr-group"));
            for (WebElement row : rows) {
                String text = row.getText().trim();
                // Skip empty placeholder rows rendered by React-Table
                if (!text.isEmpty() && text.contains("Cierra")) {
                    System.out.println("Found row: " + text.replace("\n", " | "));

                    List<WebElement> cells = row.findElements(By.cssSelector("div.rt-td"));
                    for (int i = 0; i < cells.size(); i++) {
                        String cellText = cells.get(i).getText().trim();
                        if (!cellText.isEmpty()) {
                            System.out.println("  Cell[" + i + "]: " + cellText);
                        }
                    }
                }
            }
        } finally {
            driver.quit();
        }
    }
}
