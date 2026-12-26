package day01_core_java_selenium.s08_navigation;

import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Browser Control & Session Lifecycle
 * Sub-topic: driver.get() vs. navigate().to/back/forward/refresh and close() vs. quit()
 * Slide(s): 18
 * Target URL: https://demoqa.com/text-box & https://demoqa.com/links
 */
public class NavigationAndCloseVsQuitDemo {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String baseUrl = ConfigReader.get("base.url");

        try {
            driver.manage().window().maximize();

            // 1. driver.get(url): loads page and waits for the document load event.
            driver.get(baseUrl + "/text-box");
            wait.until(ExpectedConditions.urlContains("/text-box"));
            System.out.println("After get()              : " + driver.getCurrentUrl());

            // 2. driver.navigate().to(url): equivalent load method paired with history APIs.
            driver.navigate().to(baseUrl + "/links");
            wait.until(ExpectedConditions.urlContains("/links"));
            System.out.println("After navigate().to()    : " + driver.getCurrentUrl());

            // 3. navigate().back() / forward() / refresh()
            driver.navigate().back();
            wait.until(ExpectedConditions.urlContains("/text-box"));
            System.out.println("After navigate().back()  : " + driver.getCurrentUrl());

            driver.navigate().forward();
            wait.until(ExpectedConditions.urlContains("/links"));
            System.out.println("After navigate().forward(): " + driver.getCurrentUrl());

            WebElement homeLinkBefore = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.linkText("Home")));
            driver.navigate().refresh();
            wait.until(ExpectedConditions.stalenessOf(homeLinkBefore));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Home")));
            System.out.println("After navigate().refresh(): " + driver.getCurrentUrl());

            System.out.println("Open window handles count : " + driver.getWindowHandles().size());

            // -----------------------------------------------------------------
            // close() vs. quit()
            // -----------------------------------------------------------------
            // driver.close() -> closes ONLY the currently focused tab/window.
            //                   The WebDriver session & chromedriver OS process
            //                   STAY ALIVE in the background!
            // driver.quit()  -> closes ALL browser windows/tabs, destroys the
            //                   W3C WebDriver session, and terminates chromedriver.
            // -----------------------------------------------------------------
            System.out.println("close() closes current tab only; quit() ends the entire session.");
        } finally {
            driver.quit();
        }
    }
}
