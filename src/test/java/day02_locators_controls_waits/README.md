# Day 2 — Advanced Locators, UI Controls & Waits (Slides 21–36)

Runnable **Java 17 + Selenium 4.27.0** classroom demos covering CSS selectors, dynamic XPath axes, `<select>` dropdowns, hidden radios/checkboxes, React-Table web tables, synchronization (`WebDriverWait` vs. `FluentWait`), JavaScript alerts, multiple windows, iFrames, and NIO screenshots against [https://demoqa.com/](https://demoqa.com/).

> **Why `main()` instead of `@Test`?** TestNG is introduced tomorrow on **Day 3**. Keeping Day 2 as standalone `main()` classes lets students run every demo immediately from IntelliJ / Eclipse without colliding with `mvn test`.

---

## Slide-to-Code Index

| Slide | Sub-Topic | Class / File | DemoQA URL | Run / Demo Command | Teaching Tip |
| :---: | --- | --- | --- | --- | --- |
| 21 | Day 2 Schedule & Overview | — | `https://demoqa.com/` | Slides only | Emphasize that poor waits are the #1 cause of flaky tests. |
| 22 | Locator Priority Hierarchy | — | — | Slides only | Order: `By.id` → `By.name`/`cssSelector` → relative `xpath` → `linkText`. Never use absolute XPath. |
| 23 | CSS Selectors | [`s01_css_selectors/CssSelectorsDemo.java`](s01_css_selectors/CssSelectorsDemo.java) | `/text-box` | Run `CssSelectorsDemo.main()` | Have students verify `$$("input[placeholder='Full Name']")` live in Chrome DevTools Console first. |
| 24 | Dynamic XPath Functions & Axes | [`s02_xpath/DynamicXPathAxesDemo.java`](s02_xpath/DynamicXPathAxesDemo.java) | `/text-box` | Run `DynamicXPathAxesDemo.main()` | Show the Bootstrap `col-md-3`/`col-md-9` DOM wrapper so `parent::div/following-sibling::div/input` clicks visually. |
| 25 | Native `<select>` Dropdowns | [`s03_dropdowns/Day2DropdownTest.java`](s03_dropdowns/Day2DropdownTest.java) | `/select-menu` | Run `Day2DropdownTest.main()` | Contrast native `<select>` with custom React `<div>` dropdowns that throw `UnexpectedTagNameException`. |
| 26 | Radio Buttons & Checkboxes | [`s04_radios_checkboxes/Day2RadioCheckboxTest.java`](s04_radios_checkboxes/Day2RadioCheckboxTest.java) | `/radio-button`, `/checkbox` | Run `Day2RadioCheckboxTest.main()` | Show in DevTools why clicking `#yesRadio` directly throws `ElementClickInterceptedException`. |
| 27 | React-Table Web Tables | [`s05_webtables/Day2WebTableTest.java`](s05_webtables/Day2WebTableTest.java) | `/webtables` | Run `Day2WebTableTest.main()` | DemoQA renders `div.rt-tr-group` / `div.rt-td`, not HTML `<table>`. Always filter `!text.isEmpty()`. |
| 28 | Async UI vs. `Thread.sleep()` | — | `/dynamic-properties` | Slides only | Calculate dead time: 100 tests × two 5s sleeps = 16+ wasted minutes per CI run. |
| 29 | Implicit vs. Explicit vs. Fluent Wait | [`s06_waits/Day2FluentWaitDemo.java`](s06_waits/Day2FluentWaitDemo.java) | `/dynamic-properties` | Run `Day2FluentWaitDemo.main()` | Import `org.openqa.selenium.NoSuchElementException` (not `java.util.*`). Keep implicit wait at `0s`. |
| 30 | Explicit Wait (`WebDriverWait`) | [`s06_waits/Day2ExplicitWaitTest.java`](s06_waits/Day2ExplicitWaitTest.java) | `/dynamic-properties` | Run `Day2ExplicitWaitTest.main()` | Highlight elapsed ms console output proving 500ms polling resumes the instant elements appear. |
| 31 | JavaScript Alerts | [`s07_alerts/Day2AlertsTest.java`](s07_alerts/Day2AlertsTest.java) | `/alerts` | Run `Day2AlertsTest.main()` | Call out DemoQA's exact typo: `#promtButton` (missing second `p`). Always wait with `alertIsPresent()`. |
| 32 | Multiple Browser Windows | [`s08_windows/BrowserWindowsTest.java`](s08_windows/BrowserWindowsTest.java) | `/browser-windows` | Run `BrowserWindowsTest.main()` | Stress switching back to `parent` after `driver.close()` — otherwise `NoSuchWindowException`. |
| 33 | iFrames Context Switching | [`s09_iframes/Day2IFrameTest.java`](s09_iframes/Day2IFrameTest.java) | `/frames` | Run `Day2IFrameTest.main()` | Always call `defaultContent()` between sibling frames; mention `parentFrame()` for `/nestedframes`. |
| 34 | Screenshots (`TakesScreenshot`) | [`../utils/ScreenshotHelper.java`](../utils/ScreenshotHelper.java) + [`s10_screenshots/ScreenshotDemoTest.java`](s10_screenshots/ScreenshotDemoTest.java) | `/text-box` | Run `ScreenshotDemoTest.main()` | Zero Commons IO needed — pure `java.nio.file.Files` saves to `target/screenshots/demoqa-step.png`. |
| 35 | Student Lab (15 min) | [`s11_lab/Day2ControlsLab.java`](s11_lab/Day2ControlsLab.java) | `/dynamic-properties`, `/alerts`, `/frames` | Run `Day2ControlsLab.main()` | Remind students to `scrollIntoView({block:'center'})` before clicking `#timerAlertButton`. |
| 36 | Day 2 Recap & Knowledge Check | This README (below) | — | Classroom Q&A | Bridge to Day 3: TestNG annotations, assertions & Page Object Model (POM). |

---

## Wait Strategy Quick Reference

| Wait Mechanism | Default Polling | Recommended? | Use Case |
| --- | --- | :---: | --- |
| **Implicit Wait** | Global DOM lookup | **No** (keep at `0s`) | Mixing with Explicit Wait causes unpredictable timeout multiplication. |
| **Explicit Wait** (`WebDriverWait`) | `500 ms` | **Yes (Default)** | Clickability, visibility, alerts, frame switches, window counts. |
| **Fluent Wait** (`FluentWait<WebDriver>`) | Custom (e.g., `250 ms`) | **Situational** | Slow AJAX widgets, custom exception ignoring, progress bars. |

---

## Compiling & Running

```bash
# Compile all demo classes (validates Java 17 syntax)
mvn test-compile

# Run any Day 2 demo via Maven CLI (quoted for Windows PowerShell)
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.classpathScope=test" "-Dexec.mainClass=day02_locators_controls_waits.s06_waits.Day2ExplicitWaitTest"
```

Run any class directly from IntelliJ IDEA / Eclipse via its green **Run** icon on `main(String[] args)`.

Screenshots generated by `ScreenshotDemoTest` and `Day2ControlsLab` are written to:
- `target/screenshots/demoqa-step.png`
- `target/screenshots/day2-lab.png`

---

## Day 2 Student Lab Checklist (Slide 35)

1. **`/dynamic-properties`** — Wait for `#visibleAfter` using `WebDriverWait(driver, Duration.ofSeconds(10))`.
2. **`/alerts`** — Scroll `#timerAlertButton` into view, click it (5-second delay), wait with `ExpectedConditions.alertIsPresent()`, and accept.
3. **`/frames`** — Switch to `frame2`, print `#sampleHeading` text, and return to `defaultContent()`.
4. **Screenshot** — Save a PNG screenshot to `target/screenshots/day2-lab.png` via `ScreenshotHelper.capture(driver, "day2-lab")`.

Reference solution: [`s11_lab/Day2ControlsLab.java`](s11_lab/Day2ControlsLab.java)

---

## Day 2 Knowledge Check — Quiz Answers (Slide 36)

### Q1. Why should you never mix Implicit Wait and Explicit Wait?
**Answer:** Mixing them causes **unpredictable timeout multiplication** and masks real failures. Inside an explicit `WebDriverWait` loop, every poll executes `findElement()`, which triggers the implicit wait duration if the element isn't yet present (e.g., a 10s implicit wait + 10s explicit wait can block for 20s+ or skip intermediate polling checks). **Golden Rule:** Keep implicit wait at **`0s`** and standardize on explicit `WebDriverWait` (or `FluentWait` when custom polling/exception rules are needed).

### Q2. What is the difference between `defaultContent()` and `parentFrame()`?
**Answer:**
- **`driver.switchTo().defaultContent()`** jumps all the way back to the **top-level document** (the main page), regardless of how deeply nested you are inside iframes. Always use it before switching between sibling frames (e.g., `frame1` → `frame2`).
- **`driver.switchTo().parentFrame()`** moves up **exactly one level** to the immediate enclosing iframe (essential for nested iframe hierarchies such as `https://demoqa.com/nestedframes`).

### Q3. Why did we click `label[for='yesRadio']` instead of `#yesRadio` on DemoQA?
**Answer:** Bootstrap's custom radio/checkbox CSS **visually hides the native `<input>`** (`opacity: 0` / overlapped by styled pseudo-elements) behind its associated `<label>`. Clicking `#yesRadio` directly fails with **`ElementClickInterceptedException`**. Clicking the visible `<label for="yesRadio">` triggers the browser's native label-to-input toggle cleanly, and we still verify the actual state using `driver.findElement(By.id("yesRadio")).isSelected()` on the underlying `<input>`.

---

## DemoQA Gotchas Covered in Day 2

- **Footer ad banner interception:** Call `((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);` before clicking buttons near the bottom (`#submit`, `#timerAlertButton`, `#windowButton`).
- **Exact prompt alert ID typo:** `#promtButton` (missing the second `p`).
- **Hidden radio/checkbox inputs:** Click `label[for='yesRadio']` / `label[for='tree-node-home']`, assert `.isSelected()` on `#yesRadio` / `#tree-node-home`.
- **React-Table markup:** Traverse `div.rt-tr-group` and `div.rt-td`, filtering out empty rows with `!text.isEmpty()`.
