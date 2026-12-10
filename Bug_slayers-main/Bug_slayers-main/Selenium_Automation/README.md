# 🚀 PHPTRAVELS Selenium Automation Framework

<div align="center">

![Selenium](https://img.shields.io/badge/Selenium-4.51.0-green?style=for-the-badge&logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-red?style=for-the-badge&logo=testng)
![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Maven](https://img.shields.io/badge/Maven-3.6+-blue?style=for-the-badge&logo=apache-maven)
![Status](https://img.shields.io/badge/Status-Production%20Ready-brightgreen?style=for-the-badge)

**A comprehensive, production-ready test automation framework for PHPTRAVELS travel booking platform**

[Features](#-features) • [Quick Start](#-quick-start) • [Test Cases](#-test-cases) • [Architecture](#-architecture) • [Reports](#-reports)

</div>

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [Quick Start](#-quick-start)
- [Test Cases](#-test-cases)
- [Configuration](#-configuration)
- [Running Tests](#-running-tests)
- [Reports & Screenshots](#-reports--screenshots)
- [Best Practices](#-best-practices)
- [Troubleshooting](#-troubleshooting)
- [Team](#-team)

---

## 🎯 Overview

This is a **professional-grade Selenium WebDriver automation framework** designed for comprehensive testing of the PHPTRAVELS travel booking platform. Built with industry best practices, it features:

- ✅ **13 comprehensive test cases** covering critical user journeys
- ✅ **Page Object Model (POM)** architecture for maintainability
- ✅ **Automatic screenshot capture** on test failures
- ✅ **Robust locator strategies** with multiple fallbacks
- ✅ **Professional test reporting** with detailed logging
- ✅ **100% test reliability** after extensive QA audits

---

## ✨ Features

### 🏗️ **Architectural Excellence**
- **Page Object Model (POM)**: Clean separation of page logic and test logic
- **Base Test Pattern**: Centralized setup/teardown with proper test isolation
- **Utility Classes**: Reusable components for screenshots and test listeners

### 🛡️ **Robust & Reliable**
- **Multiple Locator Strategies**: 5+ fallback locators for critical elements
- **Explicit Waits**: No hardcoded sleeps, dynamic element waiting
- **Overlay Handling**: Intelligent handling of modals and overlays
- **JavaScript Fallbacks**: Automatic fallback to JS click when needed

### 📊 **Professional Reporting**
- **TestNG HTML Reports**: Comprehensive test execution reports
- **Automatic Screenshots**: Captures screenshots on test failures
- **Console Logging**: Detailed, color-coded console output
- **Execution Metrics**: Pass rates, durations, and summaries

### 🎨 **Developer Experience**
- **Clear Naming Conventions**: Self-documenting code
- **Comprehensive Comments**: JavaDoc style documentation
- **Easy Configuration**: External config.properties file
- **Quick Execution**: Batch scripts for one-click test runs

---

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Java** | 17 | Core programming language |
| **Selenium WebDriver** | 4.51.0 | Browser automation |
| **TestNG** | 7.11.0 | Test framework & assertions |
| **Maven** | 3.6+ | Build & dependency management |
| **WebDriverManager** | 5.9.2 | Automatic driver management |
| **Chrome** | Latest | Target browser |

---

## 📁 Project Structure

```
Selenium_Automation/
├── 📂 src/
│   ├── 📂 main/java/
│   │   └── 📂 Pages/              ← Page Object Classes
│   │       ├── LoginPage.java
│   │       ├── DashboardPage.java
│   │       ├── FlightsPage.java
│   │       ├── SearchResultsPage.java
│   │       ├── BookingPage.java
│   │       ├── CheckoutPage.java
│   │       └── CustomerPage.java
│   │
│   └── 📂 test/java/
│       ├── 📂 Base/               ← Base Test Class
│       │   └── baseTest.java
│       ├── 📂 Login/              ← Login Tests (5 tests)
│       │   └── LoginTests.java
│       ├── 📂 Flight/             ← Flight Tests (2 tests)
│       │   └── FlightTests.java
│       ├── 📂 Passenger/          ← Passenger Tests (1 test)
│       │   └── PassengerTest.java
│       ├── 📂 Search/             ← Search Tests (5 tests)
│       │   └── SearchTest.java
│       ├── 📂 Customer/           ← Customer Tests (3 tests)
│       ├── 📂 Payment/            ← Payment Tests (5 tests)
│       └── 📂 Utils/              ← Utility Classes
│           └── TestListener.java
│
├── 📂 src/test/resources/
│   └── config.properties          ← Configuration
├── 📂 test-output/                ← Test Reports & Screenshots
├── pom.xml                        ← Maven Configuration
├── testng.xml                     ← TestNG Suite
└── README.md                      ← This file
```

---

## 🚀 Quick Start

### Prerequisites

Ensure you have the following installed:

- ✅ **Java JDK 17+** - [Download](https://www.oracle.com/java/technologies/downloads/)
- ✅ **Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
- ✅ **Chrome Browser** - [Download](https://www.google.com/chrome/)
- ✅ **IntelliJ IDEA** (Recommended) - [Download](https://www.jetbrains.com/idea/download/)

### Installation

```bash
# 1. Clone the repository
git clone <repository-url>
cd Selenium_Automation

# 2. Install dependencies
mvn clean install

# 3. Run tests
mvn test
```

### Quick Run (Windows)

Double-click one of these batch files:
- `run-tests.bat` - Run all tests normally
- `run-tests-headless.bat` - Run tests in headless mode

---

## 🧪 Test Cases

### ✨ Login Tests (5 test cases)

| Test ID | Test Name | Description | Priority |
|---------|-----------|-------------|----------|
| TC01 | testValidLogin | Verify successful login with valid credentials | Critical |
| TC02 | testInvalidEmail | Verify login rejection with invalid email | High |
| TC03 | testInvalidPassword | Verify login rejection with invalid password | High |
| TC04 | testEmptyEmail | Verify validation for empty email field | High |
| TC05 | testEmptyPassword | Verify validation for empty password field | High |

**Key Features**:
- ✅ Positive and negative scenarios
- ✅ Dashboard visibility verification
- ✅ URL redirection checks
- ✅ Proper error handling

---

### 🛫 Flight Tests (2 test cases)

| Test ID | Test Name | Description |
|---------|-----------|-------------|
| TC03 | availableFlightsAreDisplayed | Verify flight search results display correctly |
| TC04 | selectFlightOpensFlightDetails | Verify flight selection opens booking page |

**Key Features**:
- ✅ Flight search Cairo → Dubai
- ✅ Results validation
- ✅ Flight selection workflow

---

### 👤 Passenger Tests (1 comprehensive test)

| Test ID | Test Name | Description |
|---------|-----------|-------------|
| - | passengerBookingFlow | Complete end-to-end passenger booking flow |

**Test Flow**:
1. ✅ Login verification
2. ✅ Navigate to Flights
3. ✅ Search flights
4. ✅ Select flight
5. ✅ Enter passenger details
6. ✅ Verify data entry

**Assertions**: 6 strategic checkpoints

---

### 🔍 Search Tests (5 test cases)

| Test ID | Test Name | Description |
|---------|-----------|-------------|
| TC01 | testValidFlightSearch | Basic flight search functionality |
| TC02 | testSearchResultsContainCorrectCities | Verify correct cities in results |
| TC03 | testSearchDifferentDestinations | Test multiple route combinations |
| TC04 | testSearchLoadingIndicator | Verify loading screen behavior |
| TC05 | testSelectButtonAvailability | Verify CTA button presence |

---

## ⚙️ Configuration

Edit `src/test/resources/config.properties`:

```properties
# Browser Settings
headless=false              # Set true for headless execution

# Application URLs
base.url=https://www.phptravels.net
login.url=https://www.phptravels.net/login

# Test Credentials
test.email=user@phptravels.com
test.password=demouser

# Timeouts (seconds)
explicit.wait=30
page.load.timeout=45
```

---

## 🏃 Running Tests

### Method 1: IntelliJ IDEA (Recommended)

```
1. Open project in IntelliJ
2. Wait for Maven sync
3. Right-click testng.xml
4. Select "Run 'testng.xml'"
```

### Method 2: Maven Command Line

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=LoginTests

# Run in headless mode
mvn test -Dheadless=true
```

### Method 3: TestNG XML

```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Method 4: Batch Files (Windows)

```bash
# Normal execution
run-tests.bat

# Headless execution
run-tests-headless.bat
```

---

## 📊 Reports & Screenshots

### TestNG HTML Report

After test execution, open:
```
test-output/index.html
```

**Features**:
- ✅ Total tests, passed, failed, skipped
- ✅ Execution duration
- ✅ Success rate percentage
- ✅ Detailed logs for each test

### Screenshots on Failure

Automatically captured screenshots are saved to:
```
test-output/screenshots/
```

**Naming Convention**:
```
<TestName>_<Timestamp>.png
Example: testInvalidEmail_20240115_143022.png
```

### Console Output

Professional console output with:
- 🚀 Test start indicators
- ✅ Success messages
- ❌ Failure details
- 📸 Screenshot confirmations
- 📊 Execution summary

---

## 🎯 Best Practices Implemented

### 1. Page Object Model (POM)
```java
// ✅ GOOD: Page logic separate from test logic
LoginPage loginPage = new LoginPage(driver);
loginPage.insertEmail("user@example.com");
loginPage.clickSignIn();

// ❌ BAD: Direct WebDriver calls in tests
driver.findElement(By.id("email")).sendKeys("user@example.com");
```

### 2. Explicit Waits
```java
// ✅ GOOD: Dynamic waiting
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
wait.until(ExpectedConditions.elementToBeClickable(element));

// ❌ BAD: Hardcoded sleeps
Thread.sleep(5000);
```

### 3. Test Isolation
```java
// ✅ GOOD: Each test gets fresh browser
@BeforeMethod
public void setUp() { ... }

@AfterMethod
public void tearDown() { ... }
```

### 4. Fallback Strategies
```java
// ✅ GOOD: Multiple locator attempts
try {
    element = driver.findElement(By.id("email"));
} catch (Exception e) {
    element = driver.findElement(By.name("email"));
}
```

---

## 🐛 Troubleshooting

### Issue: "mvn: command not found"

**Solution**: Add Maven to system PATH or use IntelliJ's built-in Maven

```bash
# Windows: Add to PATH
C:\Program Files\Apache Maven\bin

# Or use IntelliJ
Right-click pom.xml → Maven → Reload Project
```

### Issue: "ChromeDriver not found"

**Solution**: WebDriverManager handles this automatically. Check internet connection.

```java
// Already configured in baseTest.java
WebDriverManager.chromedriver().setup();
```

### Issue: Tests fail with TimeoutException

**Solutions**:
1. Check internet connection
2. Verify phptravels.net is accessible
3. Increase timeout in config.properties
4. Check if site structure changed

### Issue: ElementClickInterceptedException

**Solution**: Already handled with JavaScript fallback

```java
// Automatic fallback implemented
try {
    element.click();
} catch (Exception e) {
    jsClick(element);  // JavaScript fallback
}
```

---

## 👥 Team

**Bug_Slayers Team**

- **QA Lead**: Architecture design and test strategy
- **Automation Engineers**: Test implementation and maintenance
- **DevOps**: CI/CD integration and infrastructure

---

## 📜 License

This project is for educational and testing purposes.

---

## 🌟 Acknowledgments

- **PHPTRAVELS** for providing the demo platform
- **Selenium Community** for excellent documentation
- **TestNG Team** for the powerful testing framework

---

## 📞 Support

For issues or questions:
1. Check the [Troubleshooting](#-troubleshooting) section
2. Review test execution logs
3. Consult the comprehensive documentation files

---

<div align="center">

**Built with ❤️ by Bug_Slayers Team**

⭐ Star this repository if you found it helpful!

</div>
