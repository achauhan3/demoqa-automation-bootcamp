# 5-Day Test Automation Bootcamp (`demoqa-automation`)

Day-wise, topic-wise, and sub-topic-wise **runnable Java 17 demo snippets** for teaching a 5-day (10-hour) hands-on test automation bootcamp targeting [https://demoqa.com/](https://demoqa.com/).

**Tech Stack:** Java 17+ · Apache Maven 3.8+ · Selenium 4 (`4.27.0`) · TestNG (`7.10.2`) · Cucumber BDD (`7.20.1`) · RestAssured (`5.5.0`) · Jackson (`2.18.2`) · SLF4J/Logback · GitHub Actions / Jenkins

---

## Prerequisites

1. **Java JDK 17+ LTS** installed (`java -version`)
2. **Apache Maven 3.8+** installed (`mvn -version`)
3. **Google Chrome** installed locally (Selenium Manager automatically downloads the matching `chromedriver` on first run — no `System.setProperty` or WebDriverManager needed)
4. **Internet access** on first run (to download Maven dependencies, driver binary, and reach `https://demoqa.com/`)
5. **IDE:** IntelliJ IDEA (recommended) or Eclipse — reload/sync Maven after cloning

## Quickstart

```bash
git clone https://github.com/achauhan3/demoqa-automation-bootcamp.git
cd demoqa-automation-bootcamp

# Compile all 5 days (main + test sources)
mvn test-compile
```

Expected output: `BUILD SUCCESS`.

---

## Repository Structure

```text
demoqa-automation-bootcamp/
├── pom.xml                                        # Java 17, Selenium 4, TestNG, Cucumber, RestAssured, Jackson, SLF4J/Logback
├── Jenkinsfile                                    # Declarative Jenkins CI pipeline (Day 4, Slide 60)
├── .github/workflows/ci.yml                       # GitHub Actions CI workflow (Day 4, Slide 60)
├── src/
│   ├── main/java/                                 # Reusable framework layer
│   │   ├── config/ConfigReader.java               # Day 1: Externalized properties loader
│   │   ├── factory/DriverFactory.java             # Day 3: ThreadLocal<WebDriver> + headless CI flags
│   │   ├── models/                                # Day 5: Jackson POJOs
│   │   │   ├── UserCredentials.java
│   │   │   └── AddListOfBooksRequest.java
│   │   ├── pages/                                 # Day 3: Page Object Model (zero Assert calls)
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   └── TextBoxPage.java
│   │   └── utils/TestDataHelper.java              # Day 1: Map<String, String> test data helper
│   └── test/
│       ├── java/
│       │   ├── day01_core_java_selenium/          # Slides 6–20  (s01..s09 + README.md)
│       │   ├── day02_locators_controls_waits/     # Slides 21–36 (s01..s11 + README.md)
│       │   ├── day03_testng_pom/                  # Slides 37–49 (s01..s06 + README.md)
│       │   ├── day04_cucumber_cicd/               # Slides 50–61 (README.md mapping BDD + CI files)
│       │   ├── day05_restassured_hybrid/          # Slides 62–75 (s01..s08 + README.md)
│       │   ├── runners/TestRunner.java            # Day 4: Parallel Cucumber + TestNG runner
│       │   ├── stepdefs/                          # Day 4: Hooks, LoginSteps, TextBoxSteps
│       │   └── utils/ScreenshotHelper.java        # Day 2: NIO TakesScreenshot utility
│       └── resources/
│           ├── config.properties                  # base.url, browser, api.key
│           ├── logback-test.xml                   # Console logging format for SLF4J/Logback
│           ├── testng.xml                         # Day 3 parallel TestNG suite
│           ├── testng-day5-api.xml                # Day 5 RestAssured API suite
│           └── features/
│               ├── login.feature                  # Day 4: @smoke Scenario Outline
│               └── textbox.feature                # Day 4 Lab: @smoke Text Box scenario
└── README.md
```

---

## 5-Day Curriculum & Live Demo Index

| Day | Focus Area | Folder / Guide | Slides | Primary Demo Commands |
| --- | --- | --- | :---: | --- |
| **Day 1** | Core Java OOP, Collections, `ConfigReader` & First Selenium Script | [day01_core_java_selenium/](src/test/java/day01_core_java_selenium/README.md) | 6–20 | Run `main()` classes directly from IntelliJ / Eclipse |
| **Day 2** | CSS/XPath Locators, UI Controls, Waits, Alerts, Windows, iFrames & Screenshots | [day02_locators_controls_waits/](src/test/java/day02_locators_controls_waits/README.md) | 21–36 | Run `main()` classes directly from IntelliJ / Eclipse |
| **Day 3** | TestNG Lifecycle, Assertions, `@DataProvider`, Parallel `testng.xml` & POM | [day03_testng_pom/](src/test/java/day03_testng_pom/README.md) | 37–49 | `mvn test -Ptestng-suite` |
| **Day 4** | Cucumber BDD (Gherkin, Hooks, Tags, Parallel Runner) & CI/CD | [day04_cucumber_cicd/](src/test/java/day04_cucumber_cicd/README.md) | 50–61 | `mvn test -Dtest=TestRunner -Dheadless=true -Ddataproviderthreadcount=2` |
| **Day 5** | RestAssured API Testing, Jackson POJOs, Auth, Chaining & Hybrid UI+API | [day05_restassured_hybrid/](src/test/java/day05_restassured_hybrid/README.md) | 62–75 | `mvn test -Papi-suite` |

---

## Useful Maven Commands (Bash & PowerShell)

```bash
# Compile everything (validates Java 17 compatibility across all 5 days)
mvn test-compile

# Day 3 — Run single TestNG test
mvn test -Dtest=day03_testng_pom.s04_pom.Day3LoginTest

# Day 3 — Run parallel TestNG suite (testng.xml)
mvn test -Ptestng-suite

# Day 4 — Run Cucumber @smoke scenarios (Bash / zsh)
mvn test -Dtest=TestRunner -Dcucumber.filter.tags="@smoke" -Ddataproviderthreadcount=2

# Day 4 — Run Cucumber @smoke scenarios (Windows PowerShell — quote -D flags!)
mvn test -Dtest=TestRunner "-Dcucumber.filter.tags=@smoke" -Ddataproviderthreadcount=2

# Day 4 — Headless CI run (matches GitHub Actions & Jenkinsfile)
mvn test -Dtest=TestRunner -Dheadless=true -Ddataproviderthreadcount=2

# Day 5 — Run RestAssured API suite
mvn test -Papi-suite

# Day 5 — Run Hybrid UI + API tests
mvn test -Dtest=day05_restassured_hybrid.s07_hybrid.HybridApiUiLoginTest
mvn test -Dtest=day05_restassured_hybrid.s08_lab.Day5HybridLabTest
```

### Viewing Reports & Execution Logs
- **TestNG HTML report:** `target/surefire-reports/emailable-report.html` (or `index.html` → **Reporter Output**) — includes formatted, color-coded **Execution Logs** per test method (via `logging.TestLoggingListener`) with timestamps, levels, threads, UI/API steps, expected/actual values, and stack traces on failure.
- **Cucumber HTML report:** `target/cucumber-report.html` — expand any scenario to view its embedded **Execution Logs** (`text/plain`) plus **Failure Screenshot** (`image/png`) on failed scenarios.
- **Rolling log file:** `target/logs/automation.log` (10 MB rollover, UTF-8, masks passwords and `Authorization` headers).
- **Screenshots:** `target/screenshots/`

> **Windows:** `start target/cucumber-report.html` · **macOS:** `open target/cucumber-report.html` · **Linux:** `xdg-open target/cucumber-report.html`

---

## DemoQA Gotchas Covered in This Repo

- **Fixed footer ad banner:** Buttons like `#submit` and `#timerAlertButton` are scrolled into view with `scrollIntoView({block:'center'})` before clicking.
- **Hidden radio/checkbox `<input>`:** Click `label[for='yesRadio']` (or `label[for='tree-node-home']`), then assert `.isSelected()` on the underlying `<input>`.
- **Exact typo in DemoQA ID:** Prompt alert button is `#promtButton` (missing the second `p`).
- **Bootstrap XPath on Text Box:** `<label>` and `<input>` live in sibling `col-md-3` / `col-md-9` divs, so use `//label[text()='Full Name']/parent::div/following-sibling::div/input`.
- **Book Store URL:** The UI page is `https://demoqa.com/books` (not `/bookstore`). Swagger docs live at `https://demoqa.com/swagger/`.
- **API casing & pluralization:**
  - `POST /Account/v1/User` returns **`userID`** (uppercase `ID`); `POST /BookStore/v1/Books` expects **`userId`** (lowercase `d`).
  - `POST /BookStore/v1/Books` (**plural**) adds books; `DELETE /BookStore/v1/Book` (**singular**) removes one.
  - `POST /Account/v1/GenerateToken` returns **HTTP `200` even for bad credentials** (`"status": "Failed"`, `"token": null`) — always assert both `status` and `token`.
  - Password rules: min 8 chars, 1 uppercase, 1 lowercase, 1 digit, 1 special char (e.g., `Demo@1234`). Bad password → `400` (code `1300`); duplicate username → `406`.
- **Surefire `<suiteXmlFiles>`:** Never locked unconditionally in `pom.xml` — use `-Ptestng-suite` or `-Papi-suite` so `-Dtest=ClassName` always works.
- **TestNG parallel DataProvider threads:** TestNG defaults to 10 threads; pass `-Ddataproviderthreadcount=2` to protect laptops and CI runners.

---

## License

Educational demo repository for the 5-Day Test Automation Bootcamp.
