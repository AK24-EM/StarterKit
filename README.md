# 🚀 OrangeHRM Automation — Dashboard Widget Validation

An automated UI test suite for the **OrangeHRM Demo** application built using **Selenium WebDriver 4**, **Java**, **TestNG**, and **ExtentReports 5**. The project follows the **Page Object Model (POM)** design pattern with optimized session management and dynamic reporting via a TestNG `ITestListener`.

---

## 📋 Table of Contents
- [Overview](#-overview)
- [Tech Stack](#-tech-stack)
- [Key Features & Design Patterns](#-key-features--design-patterns)
- [Project Directory Structure](#-project-directory-structure)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [Running Tests](#-running-tests)
- [Test Coverage Summary](#-test-coverage-summary)
- [Test Reports](#-test-reports)
- [Architecture & Execution Flow](#-architecture--execution-flow)

---

## 📌 Overview
This automation framework verifies the **Dashboard** module of the OrangeHRM web application. It performs complete validation on:
- Successful authentication and navigation to the Dashboard
- Dashboard page title, header, and URL state
- Visibility and header text of all standard dashboard widgets (Time at Work, My Actions, Quick Launch, Buzz, Employee Distribution charts)
- Presence and accessibility of Quick Launch shortcut buttons

---

## 🛠 Tech Stack
| Component | Technology | Version |
|---|---|---|
| **Language** | Java (JDK) | 11+ |
| **Automation Engine** | Selenium Java | 4.18.1 |
| **Test Runner** | TestNG | 7.9.0 |
| **Build & Dependency Tool** | Apache Maven | 3.6+ |
| **Driver Management** | WebDriverManager (Boni Garcia) | 5.7.0 |
| **HTML Reporting** | ExtentReports (Spark Reporter) | 5.1.1 |
| **Logging Provider** | SLF4J Simple | 2.0.12 |

---

## ✨ Key Features & Design Patterns

- **Page Object Model (POM):** Strict separation of page locators/actions from test verification logic.
- **Optimized Single-Session Execution:**
  - Browser launch and login occur **once** in `@BeforeClass`.
  - Individual tests navigate cleanly to the dashboard in `@BeforeMethod`, preventing the overhead of launching Chrome and logging in 19 times.
  - Browser session cleanly closes in `@AfterClass`.
- **Decoupled HTML Reporting via TestNG Listener:**
  - Uses `ExtentReportListener` implementing `ITestListener`.
  - Captures `onTestStart`, `onTestSuccess`, `onTestFailure`, and `onTestSkipped` dynamically, ensuring skipped or failed setup steps are never lost.
  - Generates rich interactive HTML reports using `ThreadLocal<ExtentTest>`.
- **Data-Driven Testing:** Uses TestNG `@DataProvider` to dynamically iterate through all 6 widget titles for both visibility and exact text assertions.
- **SPA Explicit Waits:** Custom explicit wait strategies using `ExpectedConditions` and `normalize-space(.)` XPath axes to handle OrangeHRM's asynchronous Vue.js rendering reliably without fragile `Thread.sleep`.

---

## 📁 Project Directory Structure

```
Starterkit/
├── pom.xml                                ← Maven dependencies and compiler plugins
├── testng.xml                             ← TestNG suite definition and listener registration
├── README.md                              ← Project documentation
│
├── base/
│   └── BaseTest.java                      ← Base configuration (@BeforeClass, @BeforeMethod, @AfterClass)
│
├── pages/                                 ← Page Object Model Classes
│   ├── LoginPage.java                     ← Login interactions & explicit wait handling
│   ├── NavigationBar.java                 ← Left sidebar navigation links
│   ├── DashboardPage.java                 ← Top-level dashboard page elements & status
│   ├── WidgetSectionPage.java             ← Widget section validations & locators
│   └── QuickLaunchPage.java               ← Quick Launch shortcut items & interactions
│
├── tests/
│   └── DashboardValidationTest.java       ← 19 TestNG test cases with DataProviders
│
├── utils/                                 ← Utility & Framework Infrastructure
│   ├── DriverFactory.java                 ← Singleton WebDriver factory with ChromeOptions
│   ├── ExtentManager.java                 ← ExtentReports singleton setup
│   └── ExtentReportListener.java          ← TestNG ITestListener for automated report logging
│
└── test-output/
    └── extent-report.html                 ← Generated interactive HTML test execution report
```

---

## ⚙️ Prerequisites
Ensure the following tools are installed on your machine:
- **Java Development Kit (JDK 11 or higher):** `java -version`
- **Apache Maven (3.6 or higher):** `mvn -version`
- **Google Chrome browser** (Latest version recommended)

---

## 🚀 Getting Started

1. **Clone or Open the Repository:**
   ```bash
   cd /path/to/Starterkit
   ```

2. **Download Dependencies & Compile:**
   ```bash
   mvn clean compile
   ```

---

## 🧪 Running Tests

### Option 1: Run via Maven CLI (Recommended)
Execute all tests using the Surefire plugin configured in `pom.xml`:
```bash
mvn test
```

### Option 2: Run with Explicit TestNG Suite
```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

### Option 3: Run via IDE
Right-click on [`testng.xml`](testng.xml) or [`DashboardValidationTest.java`](tests/DashboardValidationTest.java) in IntelliJ IDEA / Eclipse / VS Code and select **Run 'DashboardValidationTest'**.

---

## 📊 Test Coverage Summary

| Test Case | Description | Method / Annotation |
|---|---|---|
| **TC-01** | Verify Dashboard page loads and title reads `'Dashboard'` | `@Test(priority = 1)` |
| **TC-02** | Verify current URL contains `'dashboard'` | `@Test(priority = 2)` |
| **TC-03** | Data-driven: Verify visibility of all 6 widgets: <br>• Time at Work<br>• My Actions<br>• Quick Launch<br>• Buzz Latest Posts<br>• Employee Distribution by Sub Unit<br>• Employee Distribution by Location | `@Test(priority = 3, dataProvider = "widgetNames")` *(Runs 6 times)* |
| **TC-04** | Data-driven: Verify title text matches exactly for all 6 widgets | `@Test(priority = 4, dataProvider = "widgetNames")` *(Runs 6 times)* |
| **TC-05** | Verify Quick Launch section heading is visible and equals `'Quick Launch'` | `@Test(priority = 5)` |
| **TC-06** | Verify at least one Quick Launch button is rendered | `@Test(priority = 6)` |
| **TC-07** | Verify Quick Launch shortcut labels can be retrieved and are not empty | `@Test(priority = 7)` |
| **TC-09** | Verify at least 4 widgets are visible simultaneously on the dashboard | `@Test(priority = 9)` |
| **TC-10** | Smoke test: Individually assert the 4 core widgets are present | `@Test(priority = 10)` |

> *Total Executed Tests:* **19** | *Pass Rate:* **100%** (0 Failures, 0 Skips)

---

## 📈 Test Reports

After executing tests, a comprehensive HTML report is generated at:
```
test-output/extent-report.html
```

### Viewing the Report:
- **macOS:** Double click `test-output/extent-report.html` in Finder or run:
  ```bash
  open test-output/extent-report.html
  ```
- **Windows:**
  ```cmd
  start test-output\extent-report.html
  ```
- **Linux:**
  ```bash
  xdg-open test-output/extent-report.html
  ```

The report provides:
- Overall Pass/Fail metrics & pie charts
- Granular execution timelines per test
- Step-by-step `INFO` logs for each page interaction
- System and environment metadata

---

## 🔄 Architecture & Execution Flow

```mermaid
flowchart TD
    A["mvn test"] --> B["Maven reads pom.xml & dependencies"]
    B --> C["Surefire Plugin launches testng.xml"]
    C --> D["ExtentReportListener initializes ExtentReports"]
    D --> E["@BeforeClass: DriverFactory launches Chrome & logs in ONCE"]
    E --> F["Loop: 19 Tests in DashboardValidationTest"]
    F --> G["@BeforeMethod: Navigate to Dashboard URL"]
    G --> H["@Test executes using Page Objects (Explicit Waits)"]
    H --> I["TestNG Assertions verified"]
    I --> J["ExtentReportListener logs test result (PASS/FAIL/SKIP)"]
    J --> F
    F --> K["@AfterClass: DriverFactory quits browser"]
    K --> L["ExtentReportListener flushes report to disk"]
    L --> M["Build Success & extent-report.html generated"]
```
