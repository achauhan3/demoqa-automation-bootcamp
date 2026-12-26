# Day 5 — RestAssured API & Hybrid UI+API Testing (Slides 62–75)

Hands-on Java 17, TestNG 7.10.2, RestAssured 5.5.0, Jackson 2.18.2, and Selenium 4.27.0 demos targeting the DemoQA Book Store API & UI.

- **Swagger UI:** https://demoqa.com/swagger/
- **Books UI:** https://demoqa.com/books *(note: `/books`, not `/bookstore`)*
- **Login / Profile UI:** https://demoqa.com/login → https://demoqa.com/profile

## Slide-to-Code Map

| Slide #(s) | Topic / Sub-topic | File | Target URL / Endpoint |
| --- | --- | --- | --- |
| 62–64 | Schedule, HTTP Methods, Status Codes & DemoQA Swagger | *(Concept & live Swagger walkthrough)* | https://demoqa.com/swagger/ |
| 65 | First RestAssured Test (`given-when-then`, TestNG) | [`s01_get_books/Day5BooksApiTest.java`](s01_get_books/Day5BooksApiTest.java) | `GET /BookStore/v1/Books` |
| 66 | Reusable `RequestSpecification` (`@BeforeClass`) | [`s02_request_spec/BaseApiTest.java`](s02_request_spec/BaseApiTest.java) | `ConfigReader.get("base.url")` |
| 67 | Jackson POJO Serialization (`UserCredentials`) | [`../../../main/java/models/UserCredentials.java`](../../../main/java/models/UserCredentials.java) | `POST /Account/v1/User` & `/GenerateToken` |
| 68 | Create User, Generate Token & Cleanup | [`s03_pojo_auth/AccountAuthTest.java`](s03_pojo_auth/AccountAuthTest.java) | `POST /Account/v1/User`, `POST /Account/v1/GenerateToken`, `DELETE /Account/v1/User/{UUID}` |
| 69 | Request Chaining POJO (`AddListOfBooksRequest`) | [`../../../main/java/models/AddListOfBooksRequest.java`](../../../main/java/models/AddListOfBooksRequest.java) | `POST /BookStore/v1/Books` |
| 69 | Chaining: `GET` → `POST /Books` → `DELETE /Book` → cleanup | [`s04_chaining/BookStoreChainingTest.java`](s04_chaining/BookStoreChainingTest.java) | `/BookStore/v1/Books`, `/BookStore/v1/Book`, `/Account/v1/User/{UUID}` |
| 70 | Auth Patterns (Bearer OAuth2, Preemptive Basic, API Key) | [`s05_auth_patterns/AuthPatternsDemoTest.java`](s05_auth_patterns/AuthPatternsDemoTest.java) | Offline `SpecificationQuerier` verification |
| 71 | Content-Type, SLA Time & Hamcrest Body Matchers | [`s06_assertions/BookStoreAssertionTest.java`](s06_assertions/BookStoreAssertionTest.java) | `GET /BookStore/v1/Books` |
| 72 | Hybrid UI+API: API Setup → Selenium Login → API Teardown | [`s07_hybrid/HybridApiUiLoginTest.java`](s07_hybrid/HybridApiUiLoginTest.java) | `POST /User` → https://demoqa.com/login → `DELETE /User/{UUID}` |
| 73 | Student Lab: Book Store CRUD + Hybrid UI Profile Check | [`s08_lab/Day5HybridLabTest.java`](s08_lab/Day5HybridLabTest.java) | `/User`, `/GenerateToken`, `/Books`, `/User/{UUID}`, `/login` → `/profile` |
| 74–75 | 5-Day Architecture Overview & Graduation Checklist | *(Wrap-up slides)* | https://demoqa.com/ |

Suite XML: [`src/test/resources/testng-day5-api.xml`](../../resources/testng-day5-api.xml) (runs `s01`, `s03`, `s04`, `s05`, `s06` without launching a browser).

## Critical DemoQA API Rules & Quirks

| Rule / Quirk | Exact Behavior |
| --- | --- |
| **Password Policy** | Minimum 8 chars, at least 1 uppercase, 1 lowercase, 1 digit, and 1 special char (e.g., `Demo@1234`). |
| **Invalid Password** | `POST /Account/v1/User` returns HTTP `400` with JSON error code `1300`. |
| **Duplicate Username** | `POST /Account/v1/User` returns HTTP `406` (`"User exists!"`). Always append `System.currentTimeMillis()`. |
| **`userID` vs `userId` Casing** | `POST /Account/v1/User` returns **`userID`** (uppercase `ID`). `POST /BookStore/v1/Books` and `DELETE /BookStore/v1/Book` expect **`userId`** (lowercase `d`). |
| **`userName` vs `username` Casing** | `POST /Account/v1/User` and `/GenerateToken` requests expect **`userName`** (camelCase). `POST /Account/v1/User` returns **`username`** (all-lowercase). |
| **`/Books` vs `/Book` Path** | Add uses **`POST /BookStore/v1/Books`** (**plural**) → `201`. Remove uses **`DELETE /BookStore/v1/Book`** (**singular**) → `204`. |
| **`/GenerateToken` Trap** | **ALWAYS returns HTTP `200`**, even on wrong password (with `status: "Failed"` and `token: null`). Always assert both `status == "Success"` and `token != null`. |
| **Bearer Auth Required** | `GET /Account/v1/User/{UUID}` and `DELETE /Account/v1/User/{UUID}` require `.auth().oauth2(token)` (otherwise `401 Unauthorized`). Delete may return `200` or `204`. |
| **UI Login Rotates API Token** | Logging in through `https://demoqa.com/login` triggers `/Account/v1/GenerateToken` inside the frontend, **invalidating your earlier API Bearer token** (causing `401` on teardown `DELETE`). Re-call `POST /Account/v1/GenerateToken` right before cleanup in hybrid tests. |

## Live Demo Commands

Run the full browser-free Day 5 API suite:

```bash
mvn test -Papi-suite
```

Run individual API test classes *(either simple class name or fully qualified class name works in Surefire 3.5.2)*:

```bash
mvn test -Dtest=Day5BooksApiTest
mvn test -Dtest=AccountAuthTest
mvn test -Dtest=BookStoreChainingTest
mvn test -Dtest=AuthPatternsDemoTest
mvn test -Dtest=BookStoreAssertionTest
```

Example using FQCN:

```bash
mvn test -Dtest=day05_restassured_hybrid.s03_pojo_auth.AccountAuthTest
```

Run Hybrid UI + API tests (launches Chrome; add `-Dheadless=true` for CI):

```bash
mvn test -Dtest=HybridApiUiLoginTest
mvn test -Dtest=Day5HybridLabTest
mvn test -Dtest=Day5HybridLabTest -Dheadless=true
```

## Shared Dependencies Used

- `config.ConfigReader.get(String key)` — Day 1 (`src/test/resources/config.properties`: `base.url`, `browser`, `api.key`)
- `factory.DriverFactory` (`initDriver()`, `getDriver()`, `quitDriver()`) — Day 3
- `pages.LoginPage` (`new LoginPage(WebDriver)`, `open()`, `loginAs(String, String)`, `getLoggedInUserName()`) — Day 3

## Teaching Tips

1. **Open Swagger first (Slide 62):** Demo `https://demoqa.com/swagger/` live in Chrome so students spot the `userID` vs `userId` and `/Books` vs `/Book` contract differences before coding.
2. **Demonstrate the `/GenerateToken` trap (Slide 68):** Briefly pass a wrong password during live demo to show HTTP `200` with `token: null`, proving why asserting status codes alone is insufficient.
3. **Explain SLA buffer (Slide 71):** Point out why `BookStoreAssertionTest` uses `lessThan(5000L)` instead of the strict `3000L` target — public `demoqa.com` latency spikes during group classroom runs.
4. **Keep secrets out of Git (Slide 70):** Walk through `AuthPatternsDemoTest` reading `System.getenv(...)` first with safe fallbacks for offline execution.
5. **Show zero-orphan cleanup (Slides 68–73):** Always wrap user cleanup in `@AfterMethod(alwaysRun = true)` so failed assertions never leave stale accounts behind.
6. **Watch the clock on the Lab (Slide 73):** Have students verify Step 1–3 via API first before adding the bonus Selenium Profile UI verification.
