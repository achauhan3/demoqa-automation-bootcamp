# Day 1 — Core Java Essentials & Selenium Setup (Slides 6–20)

Hands-on, runnable Java 17 demos introducing WebDriver architecture, Selenium Manager, Core Java OOP/Collections/Exceptions, externalized configuration (`ConfigReader`), basic locators, and the first end-to-end DemoQA Text Box automation script.

**Target Application:** [https://demoqa.com/](https://demoqa.com/)

---

## Slide-to-Code Mapping

| Slide # | Topic / Sub-topic | File | DemoQA URL | Demo Notes / Teaching Tip |
| :---: | --- | --- | --- | --- |
| **6** | Day 1 Agenda & Timing | — | — | Keep Java concepts tied directly to how Selenium uses them in practice. |
| **7** | How Selenium 4 Talks to the Browser | — | — | Explain W3C WebDriver HTTP/JSON → `chromedriver` → CDP / Chrome pipeline. |
| **8** | Selenium Manager (Zero-Config Drivers) | — | — | Contrast old `System.setProperty(...)` with `WebDriver driver = new ChromeDriver();`. |
| **9** | Runtime Polymorphism (`WebDriver` interface) | [`s01_polymorphism/DriverPolymorphismDemo.java`](s01_polymorphism/DriverPolymorphismDemo.java) | `/text-box` | Highlight commented `EdgeDriver` / `FirefoxDriver` swaps with zero test-logic changes. |
| **10** | Collections: `List` vs. `Set` | [`s02_collections/CollectionsListVsSetDemo.java`](s02_collections/CollectionsListVsSetDemo.java) | *(No browser)* | Tie `findElements()` → `List<WebElement>` vs. `getWindowHandles()` → `Set<String>`. |
| **11** | `Map<String, String>` for Test Data | [`utils/TestDataHelper.java`](../../../main/java/utils/TestDataHelper.java)<br>[`s02_collections/TestDataMapDemo.java`](s02_collections/TestDataMapDemo.java) | *(No browser)* | Show `O(1)` lookup and consistent keys (`currentAddr`, `permanentAddr`). |
| **12** | Exception Handling (`try-catch-finally`) | [`s03_exceptions/ExceptionHandlingDemo.java`](s03_exceptions/ExceptionHandlingDemo.java) | `/text-box`, `/dynamic-properties` | Intentionally catches `NoSuchElementException`, `TimeoutException` (2s wait on 5s element), and handles `ElementClickInterceptedException`; guarantees `driver.quit()` in `finally`. |
| **13** | Externalizing Config (`config.properties`) | [`config/ConfigReader.java`](../../../main/java/config/ConfigReader.java)<br>[`s04_config/ConfigReaderDemo.java`](s04_config/ConfigReaderDemo.java) | *(Reads `src/test/resources/config.properties`)* | Point out try-with-resources, null-stream guard, and static initializer loading once. |
| **14** | First Runnable Script | [`s05_first_launch/Day1LaunchTest.java`](s05_first_launch/Day1LaunchTest.java) | `/text-box` | 5-min checklist: Chrome maximizes, prints `Title: DEMOQA`, JVM exits `0`. |
| **15–16** | DevTools Inspection & Core `By` Locators | [`s06_locators/BasicLocatorsDemo.java`](s06_locators/BasicLocatorsDemo.java) | `/text-box`, `/radio-button`, `/links` | Warn against auto-generated IDs (e.g., `react-select-2-input`) and compound class names with spaces in `By.className(...)`. |
| **17** | Filling & Submitting DemoQA Text Box | [`s07_textbox/Day1TextBoxTest.java`](s07_textbox/Day1TextBoxTest.java) | `/text-box` | Demo why `scrollIntoView({block:'center'})` clears DemoQA's fixed footer ad banner. |
| **18** | Navigation APIs & `close()` vs. `quit()` | [`s08_navigation/NavigationAndCloseVsQuitDemo.java`](s08_navigation/NavigationAndCloseVsQuitDemo.java) | `/text-box`, `/links` | Emphasize that `close()` leaves `chromedriver` running; always call `quit()` at teardown. |
| **19** | Student Lab: Automate All 4 Fields | [`s09_lab/Day1TextBoxLab.java`](s09_lab/Day1TextBoxLab.java) | `/text-box` | Fills all 4 fields, prints `#name` and `#email`, verifies `output.contains("Aarav Sharma")`. |
| **20** | Day 1 Wrap-Up & Quiz | See [Day 1 Quiz Answers](#day-1-quiz-answers-slide-20) below | — | Ask learners to answer aloud before revealing each rationale. |

---

## How to Run Day 1 Demos

**Option 1 — IDE (Recommended for Live Classroom Demos):**
Open any class above in IntelliJ IDEA or Eclipse and click the green Run arrow next to `main(String[] args)`.

**Option 2 — Maven CLI:**
Compile first:
```bash
mvn test-compile
```
Run any Day 1 `main()` class using the test classpath (so `src/test/resources/config.properties` is on the classpath):
```bash
# Example: Day 1 Launch Test
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.classpathScope=test" "-Dexec.mainClass=day01_core_java_selenium.s05_first_launch.Day1LaunchTest"

# Example: Day 1 Student Lab Solution
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.classpathScope=test" "-Dexec.mainClass=day01_core_java_selenium.s09_lab.Day1TextBoxLab"
```

> **Windows PowerShell tip:** Quote **both** `"-Dexec.classpathScope=test"` and `"-Dexec.mainClass=..."` so PowerShell does not split `-D` properties at `.` or `=`.

---

## Teaching Tips

1. **Zero `Thread.sleep()` from Day 1:** Even in intro scripts, use `WebDriverWait` with `ExpectedConditions` (implicit wait stays `0`).
2. **Never skip `finally { driver.quit(); }`:** Show students Task Manager / Activity Monitor if they forget `quit()` — orphaned `chromedriver` processes quickly eat RAM.
3. **DemoQA footer ad banner:** On standard laptop screens, `#submit` sits behind a fixed bottom ad bar. `scrollIntoView({block:'center'})` clears both footer ads and sticky headers.
4. **Shared utilities for later days:** `config.ConfigReader` and `utils.TestDataHelper` live in `src/main/java/` because later days reuse them (note that Day 2 standalone demos intentionally use literal URLs for single-file clarity).

---

## Day 1 Quiz Answers (Slide 20)

1. **Why declare `WebDriver driver = new ChromeDriver()` rather than `ChromeDriver driver = new ChromeDriver()`?**
   - Programming to the `WebDriver` interface enables **runtime polymorphism**: you can swap to `EdgeDriver`, `FirefoxDriver`, or `RemoteWebDriver` via configuration with **zero changes** to your test code. Declaring the concrete `ChromeDriver` type tightly couples tests to Chrome.

2. **Which Java collection does `driver.getWindowHandles()` return, and why does it not use a `List`?**
   - It returns `Set<String>`. Every browser window or tab has a **unique alphanumeric handle (GUID)** that can never be duplicated. A `List` allows duplicates; a `Set` enforces uniqueness.

3. **Why was `JavascriptExecutor` scrolling required before clicking `#submit` on DemoQA?**
   - DemoQA's fixed footer ad banner overlays `#submit` on standard laptop viewports, throwing `ElementClickInterceptedException`. Calling `arguments[0].scrollIntoView({block:'center'});` centers the button in the viewport, clear of both footer ads and sticky headers.
