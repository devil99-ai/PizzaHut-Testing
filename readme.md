# 🍕 Pizza Hut Automation Framework

A Selenium Test Automation Framework built using **Java, Selenium WebDriver, TestNG, Page Object Model (POM), Apache POI, Extent Reports, and Maven** for automating end-to-end Pizza Hut ordering scenarios.

---

# 🚀 Features

- Selenium WebDriver Automation
- TestNG Test Framework
- Page Object Model (POM)
- Data Driven Testing using Excel
- Apache POI Integration
- Extent Report Integration
- Screenshot Capture on Failure
- Reusable Driver Factory
- Explicit Wait Implementation
- Cross Browser Ready
- Easy to Maintain
- Maven Project

---

# 🛠 Tech Stack

| Technology | Version |
|------------|----------|
| Java | 17+ |
| Selenium | 4.x |
| TestNG | 7.x |
| Maven | Latest |
| Apache POI | 5.x |
| Extent Reports | 5.x |
| WebDriverManager | Latest |
| Chrome Browser | Latest |

---

# 📂 Project Structure

```
PizzahutAutomation
│
├── src
│   ├── main
│   │
│   └── test
│       ├── java
│       │
│       ├── BasePackage
│       │      DriverFactory.java
│       │
│       ├── TestLayer
│       │      ExcelDataProviderTest.java
│       │
│       ├── pomPackage
│       │      PomPizzaHut.java
│       │      PomPizzaHutPage.java
│       │      PomCheckout.java
│       │
│       ├── UtilPackage
│       │      excelUtils.java
│       │
│       ├── ListenerPackage
│       │      ExtentReportManager.java
│       │
│       └── reports
│
├── screenshots
│
├── reports
│
├── excel.xlsx
│
├── pom.xml
│
└── testng.xml
```

---

# 📋 Framework Design

The framework follows the **Page Object Model (POM)** design pattern.

```
TestNG Test
      │
      ▼
Page Object Classes
      │
      ▼
Selenium WebDriver
      │
      ▼
Browser
```

---

# 📌 Design Patterns Used

- Page Object Model (POM)
- Factory Pattern
- Data Driven Testing
- Listener Pattern
- Singleton (Extent Report)

---

# 📊 Reporting

The framework generates:

- HTML Extent Report
- Screenshot on Failure
- Test Execution Status
- Execution Time
- Environment Details

Report Location

```
/reports/
```

---

# 📑 Data Driven Testing

Test data is maintained inside

```
excel.xlsx
```

using **Apache POI**.

Example:

| URL | Name | Email | Phone | Location |
|-----|------|--------|----------|-------------|
| https://www.pizzahut.co.in | Souvik | abc@gmail.com | 9876543210 | Lulu Mall Bangalore |

---

# 🧪 Automated Test Scenario

The framework automates the following workflow:

1. Launch Pizza Hut website
2. Enter delivery location
3. Select location
4. Navigate to Pizza Menu
5. Add Pizza
6. Navigate to Drinks
7. Add Drink
8. Verify Basket
9. Proceed to Checkout
10. Enter Customer Details
11. Apply Gift Voucher
12. Validate Error Message
13. Capture Screenshot on Failure
14. Generate Extent Report

---

# ⚙ Prerequisites

Install:

- Java JDK 17+
- Eclipse / IntelliJ IDEA
- Maven
- Google Chrome
- ChromeDriver (handled by WebDriverManager)

---

# ▶ Running the Tests

### Using Maven

```bash
mvn clean test
```

### Using TestNG

Right Click

```
testng.xml

Run As

TestNG Suite
```

---

# 📸 Screenshots

Failure screenshots are automatically stored in

```
/screenshots
```

---

# 📈 Reports

After execution

```
reports/
```

contains

```
ExtentReport.html
```

Open it in any browser.

---

# 🧰 Maven Dependencies

- Selenium WebDriver
- TestNG
- Apache POI
- Extent Reports
- WebDriverManager
- Commons IO

---

# 🧹 Framework Best Practices

- Page Object Model
- Explicit Waits
- Reusable Components
- No Hardcoded Waits
- Data Driven Testing
- Clean Project Structure
- Screenshot on Failure
- Thread Safe Reporting

---

# 🔄 Future Enhancements

- Cross Browser Execution
- Parallel Execution
- Jenkins Integration
- Docker Support
- Selenium Grid
- Allure Reports
- CI/CD Pipeline
- GitHub Actions
- BrowserStack Integration
- API Testing Integration
- Database Validation
- Retry Analyzer

---

# 👨‍💻 Author

**Souvik Sharma**

Senior System Engineer | QA Automation Engineer

### Skills

- Selenium
- TestNG
- Java
- Maven
- Apache POI
- Extent Reports
- Page Object Model
- Cucumber
- API Testing
- Jenkins
- Git
- GitHub
- CI/CD

---

# 📄 License

This project is created for educational and automation practice purposes.