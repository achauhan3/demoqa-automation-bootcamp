package day01_core_java_selenium.s06_locators;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: DOM Inspection & Core By Locator Strategies
 * Sub-topic: By.id, By.name, By.className, By.linkText, By.partialLinkText
 * Slide(s): 15–16
 * Target URL: https://demoqa.com/text-box, https://demoqa.com/radio-button, https://demoqa.com/links
 */
public class BasicLocatorsDemo {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        String baseUrl = ConfigReader.get("base.url");

        try {
            driver.manage().window().maximize();

            // -----------------------------------------------------------------
            // 1. By.id (Preferred standard: direct, unique, fastest)
            // CAUTION: Avoid auto-generated/dynamic IDs created by frameworks
            //          (e.g., id="react-select-2-input", UUIDs, or build-time hashes)
            //          because they change across re-renders or deployments.
            // -----------------------------------------------------------------
            driver.get(baseUrl + "/text-box");
            WebElement fullName = driver.findElement(By.id("userName"));
            fullName.sendKeys("Aarav Sharma");
            System.out.println("By.id('userName') placeholder -> " + fullName.getAttribute("placeholder"));

            // -----------------------------------------------------------------
            // 2. By.className (Single class token only — never pass spaces!)
            // CAUTION: Utility classes like Bootstrap's "form-control" match
            //          multiple elements; use findElements() or a more unique locator.
            // -----------------------------------------------------------------
            List<WebElement> formControls = driver.findElements(By.className("form-control"));
            System.out.println("By.className('form-control') count -> " + formControls.size());

            // -----------------------------------------------------------------
            // 3. By.name (Great for HTML form controls with predictable name attributes)
            // On /radio-button, Yes / Impressive / No inputs all share name="like".
            // -----------------------------------------------------------------
            driver.get(baseUrl + "/radio-button");
            List<WebElement> radioOptions = driver.findElements(By.name("like"));
            System.out.println("By.name('like') count -> " + radioOptions.size());

            // -----------------------------------------------------------------
            // 4. By.linkText & 5. By.partialLinkText (Strictly for <a> anchor tags)
            // -----------------------------------------------------------------
            driver.get(baseUrl + "/links");
            WebElement homeLink = driver.findElement(By.linkText("Home"));
            System.out.println("By.linkText('Home') href -> " + homeLink.getAttribute("href"));

            WebElement noContentLink = driver.findElement(By.partialLinkText("Content"));
            System.out.println("By.partialLinkText('Content') text -> " + noContentLink.getText());
        } finally {
            driver.quit();
        }
    }
}
