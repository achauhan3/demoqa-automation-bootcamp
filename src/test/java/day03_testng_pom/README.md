# Day 3 — TestNG Framework & Page Object Model (Slides 37–49)

Target application: <https://demoqa.com/>

By the end of Day 3, students move beyond `public static void main(String[] args)` scripts into structured **TestNG 7.10.2** suites with thread-safe `ThreadLocal<WebDriver>` management, reusable **Page Objects**, structured SLF4J/Logback logging, and parallel XML execution.

---

## Slide-to-Code Mapping

| Slide #(s) | Sub-topic | File | DemoQA URL | Live Demo Command |
| :--- | :--- | :--- | :--- | :--- |
| 37–38 | Day 3 Schedule & Why TestNG vs `main()` | *(Discussion / Concepts)* | https://demoqa.com/ | — |
| 39 | TestNG 9-Annotation Execution Lifecycle | [`s01_lifecycle/TestngLifecycleDemoTest.java`](s01_lifecycle/TestngLifecycleDemoTest.java) | N/A (lifecycle console trace) | `mvn test "-Dtest=day03_testng_pom.s01_lifecycle.TestngLifecycleDemoTest"` |
| 40 | Hard `Assert` vs `SoftAssert` | [`s02_assertions/TextBoxAssertTest.java`](s02_assertions/TextBoxAssertTest.java) | https://demoqa.com/text-box | `mvn test "-Dtest=day03_testng_pom.s02_assertions.TextBoxAssertTest"` |
| 41 | Data-Driven Testing with `@DataProvider` | [`s03_dataprovider/DemoQALoginTest.java`](s03_dataprovider/DemoQALoginTest.java) | https://demoqa.com/login | `mvn test "-Dtest=day03_testng_pom.s03_dataprovider.DemoQALoginTest"` |
| 42 | Parallel Suite XML (`parallel="methods"`) | [`../../resources/testng.xml`](../../resources/testng.xml) | https://demoqa.com/ | `mvn test -Ptestng-suite` |
| 43 | Thread-Safe `ThreadLocal<WebDriver>` Factory | [`../../../main/java/factory/DriverFactory.java`](../../../main/java/factory/DriverFactory.java) | https://demoqa.com/ | Used by Day 3–5 tests |
| 44 | Page Object Model (POM) Architecture | *(Architecture rules — no `By` in tests, no `Assert` in pages)* | https://demoqa.com/ | — |
| 45 | Shared Helpers (`BasePage`) | [`../../../main/java/pages/BasePage.java`](../../../main/java/pages/BasePage.java) | https://demoqa.com/ | Extended by all Page Objects |
| 46 | Page Object Encapsulation (`LoginPage`) | [`../../../main/java/pages/LoginPage.java`](../../../main/java/pages/LoginPage.java) | https://demoqa.com/login | Used by `Day3LoginTest` |
| 47 | Clean POM Test (`Day3LoginTest`) | [`s04_pom/Day3LoginTest.java`](s04_pom/Day3LoginTest.java) | https://demoqa.com/login | `mvn test "-Dtest=day03_testng_pom.s04_pom.Day3LoginTest"` |
| 48 | Reports & Structured Logging (SLF4J + `Reporter.log`) | [`s05_reporting/ReportingAndLoggingDemoTest.java`](s05_reporting/ReportingAndLoggingDemoTest.java) | https://demoqa.com/login | `mvn test "-Dtest=day03_testng_pom.s05_reporting.ReportingAndLoggingDemoTest"` |
| 49 | Student Lab: `TextBoxPage` + `Day3TextBoxTest` | [`../../../main/java/pages/TextBoxPage.java`](../../../main/java/pages/TextBoxPage.java) & [`s06_lab/Day3TextBoxTest.java`](s06_lab/Day3TextBoxTest.java) | https://demoqa.com/text-box | `mvn test -Ptestng-suite` |

> **Headless CI Mode:** Append `-Dheadless=true` to any command above (e.g., `mvn test -Ptestng-suite -Dheadless=true`).

---

## Common Run Commands & Reports

```powershell
# Run the full Day 3 parallel suite (Day3LoginTest + Day3TextBoxTest across 2 threads)
mvn test -Ptestng-suite

# Run parallel suite headless (CI mode)
mvn test -Ptestng-suite -Dheadless=true

# Run a single demo class (quote dotted -Dtest=... values in Windows PowerShell)
mvn test "-Dtest=day03_testng_pom.s01_lifecycle.TestngLifecycleDemoTest"

# Exercise the valid-login row in DemoQALoginTest (requires a registered DemoQA account)
$env:DEMOQA_USER="your_user"; $env:DEMOQA_PASS="Demo@1234"
mvn test "-Dtest=day03_testng_pom.s03_dataprovider.DemoQALoginTest"
```

### Generated TestNG Reports

After any Maven test run, open:

- **`target/surefire-reports/emailable-report.html`** — compact single-page pass/fail summary (includes `Reporter.log(...)` messages and stack traces).
- **`target/surefire-reports/index.html`** — full interactive suite dashboard with execution times, threads, parameters, and stack traces.

---

## Day 3 Quiz Answers (Slide 49)

1. **Why does `DriverFactory` use `ThreadLocal<WebDriver>`?**
   - It gives every parallel execution thread its own isolated `WebDriver` instance so Thread 2 never overwrites URLs, clicks elements, or quits Thread 1's browser session. Always call `tlDriver.remove()` inside `quitDriver()` to avoid memory leaks on pooled threads.
2. **What happens if you omit `soft.assertAll()`?**
   - Any assertion mismatches recorded by `SoftAssert` are silently discarded — TestNG marks the test **PASS (green)**, producing a dangerous false positive.

---

## Teaching Tips

- **Slide 39 (Lifecycle):** Run `TestngLifecycleDemoTest` first — it launches no browser, completes in ~1 second, and prints all 9 annotations clearly showing `@BeforeMethod` / `@Test` / `@AfterMethod` repeating twice.
- **Slide 40 (Assertions):** Temporarily change `"DEMOQA"` or remove `soft.assertAll()` live to demonstrate immediate failure vs silent false pass.
- **Slide 41 (`@DataProvider`):** Emphasize that `DEMOQA_USER` / `DEMOQA_PASS` default to safe negative rows so CI never breaks when no account is registered yet (Day 5 creates real accounts via API!).
- **Slide 42–43 (Parallelism):** Contrast a static `WebDriver` race condition against `ThreadLocal<WebDriver>`.
- **Slide 44–47 (POM Discipline):** Point out that `LoginPage` and `TextBoxPage` contain zero `Assert` calls, and `Day3LoginTest` and `Day3TextBoxTest` contain zero `By` locators.
- **Slide 48 (Reports):** After running `ReportingAndLoggingDemoTest`, open `target/surefire-reports/emailable-report.html` in Chrome to show `Reporter.log(...)` lines embedded directly inside the report output alongside timestamps from Logback in the console.
