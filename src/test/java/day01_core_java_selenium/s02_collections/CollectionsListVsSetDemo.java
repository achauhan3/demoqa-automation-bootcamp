package day01_core_java_selenium.s02_collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Core Java Collections
 * Sub-topic: ArrayList vs. HashSet vs. LinkedHashSet (and Selenium API parallels)
 * Slide(s): 10
 * Target URL: https://demoqa.com/ (conceptual demo — no browser launch required)
 */
public class CollectionsListVsSetDemo {

    public static void main(String[] args) {
        // 1. ArrayList (List): allows duplicates, preserves insertion order, supports index access, multiple nulls
        // Selenium parallel: driver.findElements(By...) -> List<WebElement>
        //   (returns an empty List if no elements match; never throws NoSuchElementException)
        List<String> list = new ArrayList<>();
        list.add("Chrome");
        list.add("Firefox");
        list.add("Chrome"); // duplicate allowed
        list.add("Edge");
        list.add(null);
        list.add(null);     // multiple nulls allowed

        System.out.println("=== List (ArrayList) ===");
        System.out.println("Elements      : " + list);
        System.out.println("Size          : " + list.size());
        System.out.println("Index 0 (get) : " + list.get(0));
        System.out.println("Index 2 (get) : " + list.get(2));

        // 2. HashSet (Set): rejects duplicates, unordered (hash-based), no index access, at most one null
        // Selenium parallel: driver.getWindowHandles() -> Set<String>
        //   (each window/tab handle is a unique OS/browser GUID — duplicates are impossible)
        Set<String> hashSet = new HashSet<>();
        hashSet.add("WIN-101");
        hashSet.add("WIN-202");
        hashSet.add("WIN-101"); // duplicate silently ignored
        hashSet.add("WIN-303");
        hashSet.add(null);
        hashSet.add(null);      // only one null retained

        System.out.println("\n=== Set (HashSet) ===");
        System.out.println("Elements      : " + hashSet + "  (order not guaranteed)");
        System.out.println("Size          : " + hashSet.size());
        System.out.println("Iterate (for-each, no get(index)):");
        for (String handle : hashSet) {
            System.out.println("  handle = " + handle);
        }

        // 3. LinkedHashSet (Set): rejects duplicates, PRESERVES insertion order, no index access, at most one null
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("WIN-101");
        linkedHashSet.add("WIN-202");
        linkedHashSet.add("WIN-101"); // duplicate silently ignored
        linkedHashSet.add("WIN-303");
        linkedHashSet.add(null);

        System.out.println("\n=== Set (LinkedHashSet) ===");
        System.out.println("Elements      : " + linkedHashSet + "  (insertion order preserved)");
        System.out.println("Size          : " + linkedHashSet.size());

        // Quick summary tie-in to Selenium APIs
        System.out.println("\n=== Selenium API Mapping ===");
        System.out.println("findElements(By...)  -> List<WebElement>  (ordered, indexable, e.g. table rows)");
        System.out.println("getWindowHandles()   -> Set<String>       (unique window GUIDs, no duplicates)");
    }
}
