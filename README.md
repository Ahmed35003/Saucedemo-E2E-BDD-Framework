# 🚀 Saucedemo E2E BDD Framework

A complete End-to-End Test Automation Framework built for [SauceDemo](https://www.saucedemo.com/) using:

- Java 17
- Selenium WebDriver
- Cucumber BDD
- JUnit 5 Platform Suite
- Allure Reporting
- Maven
- Page Object Model (POM)

---

# 📌 Project Overview

This framework was designed as a pure automation testing project with a strong focus on:

- Maintainability
- Readability
- Scalability
- Reporting
- Stable synchronization strategy
- Clean Page Object Model implementation

The framework validates:

- Successful purchase flow
- Locked user restrictions
- Known Saucedemo UI bug behavior (`problem_user`)

---

# 🧰 Tech Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Selenium WebDriver | 4.30.0 |
| Cucumber Java | 7.20.1 |
| JUnit Jupiter | 5.11.4 |
| JUnit Platform Suite | 1.11.4 |
| Allure Reports | 2.29.1 |
| Maven Surefire Plugin | 3.5.2 |
| Maven Compiler Plugin | 3.13.0 |

---

# 🏗️ Framework Architecture

- Design Pattern: **Page Object Model (POM)**
- Testing Style: **BDD (Behavior Driven Development)**
- Runner Engine: **JUnit 5 Platform Suite**
- Reporting: **Allure + Cucumber HTML Reports**
- Wait Strategy:
    - Explicit Waits (`WebDriverWait`)
    - Zero `Thread.sleep()`
- Browser Strategy:
    - Chrome Incognito Mode
    - Screenshot capture on failure

---

# 📁 Project Structure

```text
Saucedemo-E2E-BDD-Framework/
├── pom.xml
└── src/test/
    ├── java/org/example/
    │   ├── pages/
    │   │   ├── P01_Login.java
    │   │   ├── P02_Products.java
    │   │   ├── P03_Cart.java
    │   │   └── P04_Checkout.java
    │   │
    │   ├── stepDefs/
    │   │   ├── D01_E2EStepDef.java
    │   │   └── Hooks.java
    │   │
    │   └── testRunner/
    │       └── runner.java
    │
    └── resources/
        └── features/
            └── F01_E2E_Flow.feature
```

> ⚠️ Note:
> This is a pure automation framework.
> There is NO `src/main/` directory.

---

# 🧪 Implemented Test Scenarios

## ✅ Scenario 1 — Full E2E Purchase Flow

**User:** `standard_user`

### Covered Flow

1. Login validation
2. Product selection
3. Cart verification
4. Checkout process
5. Checkout overview validation
6. Order completion
7. Logout validation

---

## ⚠️ Scenario 2 — problem_user Bug Validation

**User:** `problem_user`

This scenario validates Saucedemo’s intentionally broken checkout behavior.

### Validated Bug

```text
Error: Last Name is required
```

This negative assertion confirms the application's expected buggy behavior for this specific test user.

---

## ❌ Scenario 3 — Locked Out User

**User:** `locked_out_user`

### Validations

- Login restriction
- Error message assertion
- URL remains on login page

Expected error:

```text
Epic sadface: Sorry, this user has been locked out.
```

---

# ⚙️ Browser Configuration

Chrome is configured with:

```text
--start-maximized
--remote-allow-origins=*
--incognito
--disable-notifications
--disable-infobars
```

### Why Incognito Mode?

Incognito mode was intentionally used to eliminate:

- Save password popups
- Password leak detection alerts
- Credential manager interruptions

This approach keeps execution cleaner than using Chrome prefs maps.

---

# ⏳ Synchronization Strategy

The framework uses:

- Explicit Waits (`WebDriverWait`)
- `ExpectedConditions`
- `Duration.ofSeconds(10)`

### Important

✅ No `Thread.sleep()` exists anywhere in the framework.

---

# 📊 Reporting

## 1️⃣ Allure Report

Integrated using:

```xml
io.qameta.allure:allure-cucumber7-jvm
```

### Features

- Step-level reporting
- Failure screenshots
- Environment logging
- Scenario tracking

### Environment Parameters Logged

- Browser
- Target URL
- OS
- Java Version

---

## 2️⃣ Cucumber HTML Report

Automatically generated after execution.

### Report Location

```text
target/cucumber-reports/cucumber.html
```

---

# 📸 Screenshot on Failure

If any scenario fails:

- Screenshot is captured automatically
- Attached directly into Allure Report

Implemented inside:

```text
Hooks.java
```

Using:

```java
@Attachment(type = "image/png")
```

---

# 🧩 Coding Standards

| Standard | Implementation |
|---|---|
| Design Pattern | POM |
| Assertions | JUnit 5 |
| Wait Strategy | Explicit Waits |
| Locators | private final By |
| Dynamic Locators | Supported |
| Thread.sleep() | Not Used |
| Naming Convention | Structured Prefix System |
| Comments | English |

---

# 🏷️ Naming Convention

| Type | Pattern |
|---|---|
| Feature Files | `F01_` |
| Page Classes | `P01_` |
| Step Definitions | `D01_` |
| Hooks | `Hooks` |
| Runner | `runner` |

---

# ▶️ Execution Commands

## Run Smoke Tests

```bash
mvn clean test
```

---

## Generate Allure Report

```bash
mvn allure:report
```

---

## Serve Allure Report

```bash
allure serve "allure - results"
```

---

# 📂 Generated Report Locations

After executing the test suite using:

```bash
mvn clean test
```

The following reports will be generated automatically:

## Allure Raw Results

```text
target/allure-results/
```

## Cucumber HTML Report

```text
target/cucumber-reports/cucumber.html
```

---

# 🔧 Prerequisites

| Requirement | Version |
|---|---|
| Java JDK | 19+ |
| Maven | 3.9+ |
| Allure CLI | 2.29+ |
| Chrome Browser | Latest |
| Git | Latest |

---

# 🧠 Key Technical Decisions

## 1️⃣ JUnit 5 Platform Suite Instead of Legacy Runner

The framework uses:

```java
@Suite
@IncludeEngines("cucumber")
```

instead of the old `@RunWith(Cucumber.class)` approach.

This provides cleaner JUnit 5 integration and modern execution support.

---

## 2️⃣ Configuration via @ConfigurationParameter

All Cucumber configuration is managed directly inside:

```text
runner.java
```

No external:

```text
junit-platform.properties
```

file is used.

---

## 3️⃣ problem_user Isolation

`problem_user` was intentionally separated into its own scenario because Saucedemo introduces broken checkout behavior for this account.

This allows:

- Cleaner reporting
- Better bug validation
- Easier maintenance

---

# 📈 Framework Metrics

| Metric | Count |
|---|---|
| Total Scenarios | 3 |
| Total Assertions | 24 |
| Total Page Classes | 4 |
| Total Locators | 28 |
| Total @Step Annotations | 14 |

---
# 📸 Reporting Preview

## Allure Report Overview

![Allure Overview](screenshots/allure-overview.png)

---

## Allure Suites

![Allure suites](screenshots/allure-suites.png)

---



# 👨‍💻 Author

Ahmed Abdelmawgod

## GitHub Repository

https://github.com/Ahmed35003/Saucedemo-E2E-BDD-Framework