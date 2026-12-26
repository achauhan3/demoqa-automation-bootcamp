package day02_locators_controls_waits.s05_webtables;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Day 2 | Topic: UI Controls | Sub-topic: Reading Dynamic Web Tables
 * Slide: #27
 * DemoQA URL: https://demoqa.com/webtables
 *
 * DemoQA now renders its web table as standard HTML &lt;table&gt;/&lt;tbody&gt;/&lt;tr&gt;/&lt;td&gt;
 * (older DemoQA versions used React-Table {@code div.rt-tr-group} / {@code div.rt-td}).
 * Filtering with {@code !text.isEmpty()} keeps traversal safe if placeholder rows are present.
 */
public class Day2WebTableTest {

    private static final String URL = "https://demoqa.com/webtables";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(URL);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(d -> d.findElements(By.cssSelector("table tbody tr"))
                    .stream()
                    .anyMatch(r -> !r.getText().trim().isEmpty()));

            String targetName = "Cierra";
            boolean found = false;
            List<WebElement> rows = driver.findElements(By.cssSelector("table tbody tr"));
            for (WebElement row : rows) {
                String text = row.getText().trim();
                // Skip empty placeholder rows if present
                if (!text.isEmpty() && text.contains(targetName)) {
                    found = true;
                    System.out.println("Found row: " + text.replace("\n", " | "));

                    List<WebElement> cells = row.findElements(By.cssSelector("td"));
                    for (int i = 0; i < cells.size(); i++) {
                        String cellText = cells.get(i).getText().trim();
                        if (!cellText.isEmpty()) {
                            System.out.println("  Cell[" + i + "]: " + cellText);
                        }
                    }
                }
            }
            if (!found) {
                System.out.println("No row found containing: " + targetName);
            }
        } finally {
            driver.quit();
        }
    }
}
