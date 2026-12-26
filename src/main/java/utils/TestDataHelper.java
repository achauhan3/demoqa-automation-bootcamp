package utils;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Collections & Test Data Modeling
 * Sub-topic: Storing DemoQA Text Box form fields in Map<String, String>
 * Slide(s): 11, 19 (Lab)
 * Target URL: https://demoqa.com/text-box
 */
public final class TestDataHelper {

    private TestDataHelper() {
        // Utility class — prevent instantiation
    }

    /**
     * Returns a fresh {@link Map} of sample user data for the DemoQA Text Box form.
     * Uses {@link LinkedHashMap} so console output preserves insertion order.
     *
     * @return map containing keys: name, email, currentAddr, permanentAddr
     */
    public static Map<String, String> getTextBoxUser() {
        Map<String, String> data = new LinkedHashMap<>();
        data.put("name", "Aarav Sharma");
        data.put("email", "aarav.sharma@example.com");
        data.put("currentAddr", "Baner Road, Pune");
        data.put("permanentAddr", "Hinjawadi Phase 1, Pune");
        return data;
    }
}
