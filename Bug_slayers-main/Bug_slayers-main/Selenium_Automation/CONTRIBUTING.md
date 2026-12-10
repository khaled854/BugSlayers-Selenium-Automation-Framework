# 🤝 Contributing to PHPTRAVELS Selenium Automation

Thank you for your interest in contributing to this project! This document provides guidelines and best practices for contributing.

---

## 📋 Table of Contents

- [Code of Conduct](#-code-of-conduct)
- [Getting Started](#-getting-started)
- [Development Workflow](#-development-workflow)
- [Coding Standards](#-coding-standards)
- [Testing Guidelines](#-testing-guidelines)
- [Pull Request Process](#-pull-request-process)
- [Project Structure](#-project-structure)

---

## 🤝 Code of Conduct

### Our Standards

- ✅ Be respectful and inclusive
- ✅ Focus on constructive feedback
- ✅ Accept responsibility for mistakes
- ✅ Prioritize project goals

### Not Acceptable

- ❌ Harassment or discriminatory language
- ❌ Trolling or inflammatory comments
- ❌ Public or private harassment
- ❌ Unprofessional conduct

---

## 🚀 Getting Started

### 1. Fork & Clone

```bash
# Fork the repository on GitHub
# Then clone your fork
git clone https://github.com/YOUR_USERNAME/selenium-automation.git
cd selenium-automation
```

### 2. Set Up Development Environment

```bash
# Install dependencies
mvn clean install

# Verify setup
mvn test -Dtest=LoginTests
```

### 3. Create Feature Branch

```bash
git checkout -b feature/your-feature-name
# or
git checkout -b bugfix/issue-number-description
```

---

## 🔄 Development Workflow

### Branch Naming Convention

```
feature/add-booking-tests
bugfix/fix-login-timeout
enhancement/improve-error-handling
docs/update-readme
```

### Commit Message Format

```
<type>: <subject>

<body>

<footer>
```

**Types**:
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation only
- `style`: Formatting, missing semicolons, etc.
- `refactor`: Code restructuring
- `test`: Adding tests
- `chore`: Maintenance tasks

**Example**:
```
feat: add hotel booking test suite

Implemented comprehensive test suite for hotel booking workflow
including room selection, guest details, and payment verification.

Closes #42
```

---

## 📝 Coding Standards

### Java Style Guide

#### 1. Naming Conventions

```java
// Classes: PascalCase
public class LoginPage { }

// Methods: camelCase
public void insertEmail(String email) { }

// Variables: camelCase
private WebDriver driver;

// Constants: UPPER_SNAKE_CASE
private static final int MAX_TIMEOUT = 30;
```

#### 2. Page Object Model

```java
// ✅ GOOD: Proper POM structure
public class LoginPage {
    private WebDriver driver;
    
    // Locators as private
    private By emailField = By.id("email");
    
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    
    // Public methods for actions
    public void insertEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }
}

// ❌ BAD: Direct WebDriver in tests
driver.findElement(By.id("email")).sendKeys("user@example.com");
```

#### 3. Explicit Waits

```java
// ✅ GOOD: Explicit waits
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
wait.until(ExpectedConditions.elementToBeClickable(element));

// ❌ BAD: Thread.sleep
Thread.sleep(5000);
```

#### 4. Locator Strategies

**Priority Order**:
1. ID
2. Name
3. CSS Selector
4. XPath (last resort)

```java
// ✅ GOOD: ID (fastest, most stable)
By emailField = By.id("email");

// ✅ ACCEPTABLE: CSS
By emailField = By.cssSelector("input[type='email']");

// ⚠️ USE WITH CAUTION: XPath (slower, brittle)
By emailField = By.xpath("//input[@type='email']");
```

#### 5. Comments & Documentation

```java
/**
 * Logs into the application with provided credentials
 * 
 * @param email User email address
 * @param password User password
 * @return DashboardPage object if login successful
 * @throws RuntimeException if login fails
 */
public DashboardPage login(String email, String password) {
    // Implementation
}
```

---

## 🧪 Testing Guidelines

### Test Structure

```java
@Test(priority = 1, description = "Verify successful login with valid credentials")
public void testValidLogin() {
    // 1. Arrange - Setup test data
    String email = "user@example.com";
    String password = "password123";
    
    // 2. Act - Execute test actions
    loginPage.insertEmail(email);
    loginPage.insertPassword(password);
    DashboardPage dashboard = loginPage.clickSignIn();
    
    // 3. Assert - Verify expected outcome
    Assert.assertTrue(dashboard.isDisplayed(), "Dashboard should be visible after login");
}
```

### Assertion Best Practices

```java
// ✅ GOOD: Descriptive assertion messages
Assert.assertTrue(element.isDisplayed(), 
    "Login button should be visible on the page");

// ❌ BAD: No message
Assert.assertTrue(element.isDisplayed());

// ✅ GOOD: Multiple specific assertions
Assert.assertEquals(actualEmail, expectedEmail);
Assert.assertTrue(url.contains("/dashboard"));

// ❌ BAD: Single generic assertion
Assert.assertTrue(true);
```

### Test Independence

```java
// ✅ GOOD: Each test is independent
@BeforeMethod
public void setUp() {
    driver = new ChromeDriver();
    loginPage = new LoginPage(driver);
}

@AfterMethod
public void tearDown() {
    driver.quit();
}

// ❌ BAD: Tests depend on each other
@BeforeClass  // Runs once for all tests
public void setUp() { }
```

---

## 🔍 Pull Request Process

### 1. Before Submitting

**Checklist**:
- [ ] Code follows project style guide
- [ ] All tests pass locally (`mvn test`)
- [ ] New tests added for new features
- [ ] Documentation updated if needed
- [ ] Commit messages follow convention
- [ ] No merge conflicts with main branch

### 2. PR Title Format

```
<type>: <clear description>

Examples:
feat: Add hotel booking test suite
fix: Resolve timeout in login tests
docs: Update setup instructions in README
```

### 3. PR Description Template

```markdown
## Description
Brief description of changes

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Enhancement
- [ ] Documentation

## Testing
- [ ] All existing tests pass
- [ ] New tests added
- [ ] Manual testing completed

## Screenshots (if applicable)
Add screenshots here

## Related Issues
Closes #123
```

### 4. Review Process

1. Submit PR to `develop` branch (not `main`)
2. Wait for automated tests to pass
3. Address review comments
4. Squash commits if requested
5. PR merged by maintainer

---

## 📂 Project Structure

### Adding New Tests

```
src/test/java/
└── NewFeature/
    └── NewFeatureTests.java
```

### Adding New Page Objects

```
src/main/java/
└── Pages/
    └── NewFeaturePage.java
```

### File Naming

- Test classes: `*Tests.java` or `*Test.java`
- Page objects: `*Page.java`
- Utilities: Descriptive names

---

## 🐛 Reporting Issues

### Bug Report Template

```markdown
**Describe the bug**
Clear description of what happened

**To Reproduce**
Steps to reproduce:
1. Go to '...'
2. Click on '...'
3. See error

**Expected behavior**
What should happen

**Screenshots**
If applicable

**Environment**
- OS: [e.g., Windows 10]
- Browser: [e.g., Chrome 120]
- Java Version: [e.g., 17]
```

---

## 📚 Additional Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/documentation-main.html)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Page Object Model](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)

---

## ❓ Questions?

If you have questions:
1. Check existing documentation
2. Search closed issues
3. Ask in discussions

---

## 🙏 Thank You!

Your contributions make this project better for everyone!

---

**Bug_Slayers Team**
