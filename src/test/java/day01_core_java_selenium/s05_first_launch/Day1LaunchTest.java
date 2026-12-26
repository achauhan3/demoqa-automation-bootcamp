package day01_core_java_selenium.s05_first_launch;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: First Runnable Selenium Script
 * Sub-topic: Launching Chrome, maximizing, navigating via ConfigReader, printing title
 * Slide(s): 14
 * Target URL: https://demoqa.com/text-box
 */
public class Day1LaunchTest {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get(ConfigReader.get("base.url") + "/text-box");
            System.out.println("Title: " + driver.getTitle()); // Expected: DEMOQA
        } finally {
            driver.quit(); // Always terminate browser & chromedriver session
        }
    }
}
