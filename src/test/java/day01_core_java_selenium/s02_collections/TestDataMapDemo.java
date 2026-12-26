package day01_core_java_selenium.s02_collections;

import utils.TestDataHelper;

import java.util.Map;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Core Java Collections
 * Sub-topic: Using Map<String, String> for O(1) key-value test data lookup
 * Slide(s): 11
 * Target URL: https://demoqa.com/text-box (uses shared TestDataHelper)
 */
public class TestDataMapDemo {

    public static void main(String[] args) {
        // Fetch structured form data as a single Map instead of passing 4+ parameters
        Map<String, String> user = TestDataHelper.getTextBoxUser();

        // O(1) average-time lookup by key
        System.out.println("=== Direct Key Lookups ===");
        System.out.println("name          -> " + user.get("name"));
        System.out.println("email         -> " + user.get("email"));
        System.out.println("currentAddr   -> " + user.get("currentAddr"));
        System.out.println("permanentAddr -> " + user.get("permanentAddr"));

        // Safe lookup when a key might be optional
        System.out.println("has 'phone'?  -> " + user.containsKey("phone"));
        System.out.println("phone default -> " + user.getOrDefault("phone", "N/A"));

        // Iterate over all key-value pairs via entrySet()
        System.out.println("\n=== All Entries (entrySet) ===");
        for (Map.Entry<String, String> entry : user.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }
    }
}
