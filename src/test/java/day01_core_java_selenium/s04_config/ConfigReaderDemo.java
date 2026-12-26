package day01_core_java_selenium.s04_config;

import config.ConfigReader;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Externalized Configuration
 * Sub-topic: Reading properties via ConfigReader.get(key)
 * Slide(s): 13
 * Target URL: https://demoqa.com/ (read from src/test/resources/config.properties)
 */
public class ConfigReaderDemo {

    public static void main(String[] args) {
        String baseUrl = ConfigReader.get("base.url");
        String browser = ConfigReader.get("browser");
        String missing = ConfigReader.get("nonexistent.key");

        System.out.println("base.url        : " + baseUrl);
        System.out.println("browser         : " + browser);
        System.out.println("nonexistent.key : " + missing);
        System.out.println("Resolved URL    : " + baseUrl + "/text-box");
    }
}
