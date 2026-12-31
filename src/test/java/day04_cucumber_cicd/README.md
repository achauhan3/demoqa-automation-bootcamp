# Day 4 — Cucumber BDD & CI/CD (Slides 50–61)

This folder documents **Day 4** of the 5-Day Test Automation Bootcamp targeting `https://demoqa.com/`.  
Because Cucumber organizes files by convention (`features/`, `stepdefs/`, `runners/`) and CI/CD configs live at the repository root, the runnable assets reside in their standard Maven/CI locations and are indexed below.

---

## Slide-to-File Mapping

| Slide # | Topic / Sub-topic | File(s) | DemoQA URL |
| --- | --- | --- | --- |
| 50 | Day 4 Schedule & Overview | — (Lecture) | `https://demoqa.com/` |
| 51 | BDD & The Three Amigos (*Discuss → Formulate → Automate*) | — (Lecture) | `https://demoqa.com/` |
| 52 | Gherkin Syntax (Declarative vs. Imperative) | — (Lecture) | `https://demoqa.com/` |
| 53 | **Code Step 18:** `login.feature` (`@smoke` `Scenario Outline` + 2 `Examples` rows) | `src/test/resources/features/login.feature` | `https://demoqa.com/login` |
| 54 | Step Definitions & Cucumber Expressions (`{string}`, `{int}`, `{word}`) | — (Lecture) | `https://demoqa.com/` |
| 55 | **Code Step 19:** Reusing `LoginPage` in `LoginSteps.java` | `src/test/java/stepdefs/LoginSteps.java` | `https://demoqa.com/login` |
| 56 | **Code Step 20:** Cucumber Hooks & Failure Screenshots (`OutputType.BYTES`) | `src/test/java/stepdefs/Hooks.java` | `https://demoqa.com/` |
| 57 | **Code Step 21:** Parallel TestNG + Cucumber Runner | `src/test/java/runners/TestRunner.java` | `https://demoqa.com/` |
| 58 | Filtering Scenarios with Cucumber Tags (`@smoke`, `and`, `or`, `not`) | `src/test/java/runners/TestRunner.java` (CLI override) | `https://demoqa.com/` |
| 59 | Maven CLI & Headless Execution + HTML Report | — (CLI Demo) | `https://demoqa.com/` |
| 60 | CI/CD Integration: GitHub Actions & Jenkins | `.github/workflows/ci.yml`, `Jenkinsfile` | `https://demoqa.com/` |
| 61 | **Student Lab & Quiz:** Text Box Flow | `src/test/resources/features/textbox.feature`, `src/test/java/stepdefs/TextBoxSteps.java` | `https://demoqa.com/text-box` |

---

## Shared Day 3 Contracts Reused

Day 4 step definitions and hooks contain **zero `By` locators** and reuse the Day 3 Page Objects and factory directly:

- `factory.DriverFactory` — `initDriver()`, `getDriver()`, `quitDriver()`
- `pages.LoginPage` — `new LoginPage(WebDriver)`, `open()`, `loginAs(String, String)`, `getErrorText()`
- `pages.TextBoxPage` — `new TextBoxPage(WebDriver)`, `open()`, `fillForm(String name, String email, String currentAddr, String permanentAddr)`, `submit()`, `getOutputName()`, `getOutputEmail()`

---

## Live Demo CLI Commands

### 1. Local Headed Run (Interactive Debugging)

**Bash / Zsh:**
```bash
mvn test -Dtest=TestRunner -Ddataproviderthreadcount=2
```

**Windows PowerShell:**
```powershell
mvn test -Dtest=TestRunner -Ddataproviderthreadcount=2
```

### 2. Run `@smoke` Tag Only

**Bash / Zsh:**
```bash
mvn test -Dtest=TestRunner -Dcucumber.filter.tags="@smoke" -Ddataproviderthreadcount=2
```

**Windows PowerShell (quote the entire `-D` argument so PowerShell does not split on `.` or `@`):**
```powershell
mvn test -Dtest=TestRunner "-Dcucumber.filter.tags=@smoke" -Ddataproviderthreadcount=2
```

### 3. Boolean Tag Expressions (Exclude Work-in-Progress)

**Bash / Zsh:**
```bash
mvn test -Dtest=TestRunner -Dcucumber.filter.tags="@smoke and not @wip" -Ddataproviderthreadcount=2
```

**Windows PowerShell:**
```powershell
mvn test -Dtest=TestRunner "-Dcucumber.filter.tags=@smoke and not @wip" -Ddataproviderthreadcount=2
```

### 4. Headless CI Run (Exact Command Used in GitHub Actions & Jenkins)

**Bash / Zsh & PowerShell:**
```bash
mvn test -Dtest=TestRunner -Dheadless=true -Ddataproviderthreadcount=2
```

### 5. Open the Generated HTML Report & Execution Logs

Each scenario in `target/cucumber-report.html` automatically embeds:
- **Execution Logs** (`text/plain`) captured per thread via `logging.ThreadBufferAppender` + `logging.ThreadLogBuffer` (timestamps, thread, level, MDC scenario name, step progress, and Page Object actions — passwords masked).
- **Failure Screenshot** (`image/png`) attached via `OutputType.BYTES` whenever a scenario fails.

Persistent rolling logs are also written to `target/logs/automation.log`.

- **macOS:**
  ```bash
  open target/cucumber-report.html
  ```
- **Linux:**
  ```bash
  xdg-open target/cucumber-report.html
  ```
- **Windows (PowerShell):**
  ```powershell
  start target/cucumber-report.html
  ```

### Jenkins Pipeline Notes

- In `Jenkinsfile`, the tool labels `'Maven-3.9'` and `'JDK-17'` must exactly match the names configured under **Manage Jenkins → Tools**.
- `pom.xml` wires `-Ddataproviderthreadcount=2` cleanly via Surefire's `<properties>` block (backed by `<dataproviderthreadcount>2</dataproviderthreadcount>`), so parallel thread count defaults to `2` and can still be overridden on the CLI without locking `<suiteXmlFiles>`.

---

## Instructor Teaching Tips & Common Traps

1. **Lifecycle Annotation Trap (Slide 56):** Always import `@Before` and `@After` from `io.cucumber.java` — **not** `org.testng.annotations`. TestNG annotations bypass Cucumber's `Scenario` parameter injection and break failure screenshot attachments.
2. **Keep `@Before` in `Hooks.java` (Slide 61):** Never put `@Before` inside a step-definition class whose field initializer calls `DriverFactory.getDriver()`, or the field could capture `null` before the browser starts.
3. **Default 10-Thread Warning (Slide 57):** `@DataProvider(parallel = true)` defaults to **10 parallel threads**. Always cap it on laptops and CI runners using `-Ddataproviderthreadcount=2`.
4. **Do Not Lock `<suiteXmlFiles>` in Default Surefire (Slide 60):** In `pom.xml`, keep `<suiteXmlFiles>` inside Maven profiles (`-Ptestng-suite`, `-Papi-suite`). Locking it in the default `<build>` causes Maven to ignore `-Dtest=TestRunner`.
5. **Preserve Evidence on Failure (Slide 60):** Use `if: always()` in GitHub Actions and `post { always { ... } }` in Jenkins so `target/cucumber-report.html` (with embedded failure screenshots) is always uploaded even when tests fail.
6. **Maven Dependency Caching (Slide 60):** Point out `cache: 'maven'` on `actions/setup-java@v4` — it saves 30–60 seconds on every pipeline run.
7. **PowerShell Quoting:** Remind Windows students to wrap `-Dcucumber.filter.tags=...` in double quotes (`"-Dcucumber.filter.tags=@smoke"`).
8. **Exact DemoQA Error Text (Slide 53):** The login error banner renders `"Invalid username or password!"` (including the trailing exclamation mark).

---

## Day 4 Quick Quiz Answers (Slide 61)

1. **Why use `OutputType.BYTES` in `@After` Hooks?**
   - `scenario.attach(bytes, "image/png", "Failure Screenshot")` embeds the PNG image directly inside the single-file `target/cucumber-report.html` report with **zero external file-path dependencies**. That makes the report completely portable as a single CI artifact in GitHub Actions or Jenkins.

2. **What is the difference between `Scenario` and `Scenario Outline`?**
   - `Scenario` executes **once** with static, hard-coded values.
   - `Scenario Outline` is a **parameterized template** using `<placeholder>` tokens paired with an `Examples:` data table. Cucumber executes it **once per row** as an isolated test case with its own pass/fail result — analogous to TestNG's `@DataProvider`.
