# Serenity BDD – Login Test Suite

Automated login tests for **https://practicetestautomation.com/practice-test-login/**
using **Selenium + Cucumber 7 + Serenity BDD**.

---

## Tech Stack

| Layer          | Library / Tool                        |
|----------------|---------------------------------------|
| Language       | Java 11+                              |
| Build          | Maven 3.8+                            |
| BDD Framework  | Cucumber 7                            |
| Reporting      | Serenity BDD 4.x                      |
| Browser Driver | Selenium 4 + WebDriverManager         |
| Assertions     | AssertJ                               |
| Runner         | JUnit 4 (via `CucumberWithSerenity`)  |

---

## Project Structure

```
serenity-login-demo/
├── pom.xml
└── src/test/
    ├── java/com/demo/
    │   ├── pages/
    │   │   ├── LoginPage.java          # Page Object – login form
    │   │   └── LoggedInPage.java       # Page Object – success page
    │   ├── steps/
    │   │   └── LoginSteps.java         # Cucumber step definitions
    │   └── runner/
    │       └── LoginTestRunner.java    # JUnit / Serenity runner
    └── resources/
        ├── features/
        │   └── login.feature           # Gherkin scenarios
        └── serenity.conf               # WebDriver & Serenity config
```

---

## Scenarios Covered

| Tag        | Scenario                        | Expected Outcome               |
|------------|---------------------------------|--------------------------------|
| `@positive`| Login with valid credentials    | Redirected; "Congratulations"  |
| `@negative`| Login with invalid username     | Error: "Your username is invalid!" |
| `@negative`| Login with invalid password     | Error: "Your password is invalid!" |

---

## Running the Tests

### Prerequisites
- Java 11 or later
- Maven 3.8 or later
- Google Chrome installed (WebDriverManager downloads the matching driver automatically)

### Run all scenarios (headed)
```bash
mvn clean verify
```

### Run only the positive scenario
```bash
mvn clean verify -Dcucumber.filter.tags="@positive"
```

### Run headless (CI / Docker)
The `serenity.conf` already enables `--headless=new` by default.
Remove that switch from `chrome.switches` for a headed run.

---

## Viewing the Report

After `mvn clean verify` completes, open:

```
target/site/serenity/index.html
```

The Serenity report includes:
- Step-by-step narrative for every scenario
- Screenshots after each step
- Pass / fail / pending summary dashboard

---

## Credentials Used

| Field    | Value        |
|----------|--------------|
| Username | `student`    |
| Password | `Password123`|
