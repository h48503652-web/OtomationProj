# 🇮🇱 Bituach Leumi Automation Project

![Java](https://img.shields.io/badge/Java-11%2B-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.18-green)
![JUnit5](https://img.shields.io/badge/JUnit-5-red)
![Maven](https://img.shields.io/badge/Build-Maven-blue)
![ExtentReports](https://img.shields.io/badge/Reporting-ExtentReports-purple)

## 📌 Overview (סקירה כללית)
This project is a robust Test Automation Framework designed for the **National Insurance Institute of Israel (Bituach Leumi)** website.
It automates complex user flows, calculators, and navigation scenarios using **Selenium WebDriver** and **Java**, following the **Page Object Model (POM)** design pattern.

הפרויקט הינו תשתית אוטומציה שנבנתה עבור אתר ביטוח לאומי. הוא מדמה פעולות משתמש מורכבות, בדיקת מחשבונים וניווט באתר, תוך שימוש בעקרונות פיתוח מתקדמים.

---

## 🛠️ Tech Stack (טכנולוגיות)
* **Language:** Java (JDK 11)
* **Core Engine:** Selenium WebDriver
* **Test Runner:** JUnit 5 (Jupiter)
* **Build Tool:** Maven
* **Design Pattern:** Page Object Model (POM)
* **Reporting:** ExtentReports 5 (HTML Reports + Screenshots)
* **Utilities:** Commons-IO, WebDriverManager

---

## 🚀 Key Features (פיצ'רים מרכזיים)

### 1. 💰 Unemployment Benefits Calculator (מחשבון דמי אבטלה)
* Complex flow automation including dynamic forms.
* Handling dynamic WebElements with unstable IDs using **Advanced CSS Selectors & XPath**.
* **Smart Scrolling:** Automated handling of elements hidden by floating headers/footers (`JavascriptExecutor`).
* Dynamic table data entry (looping through salary inputs).
* Waiting for asynchronous calculation results.

### 2. 🧭 Navigation & Breadcrumbs (בדיקות ניווט)
* **Parameterized Tests:** Running the same test logic with multiple data sets (CsvSource).
* Verifying site navigation structure across 5 different categories (Children, Old Age, Unemployment, etc.).

### 3. 📊 Smart Reporting (דוחות חכמים)
* Integrated **ExtentReports** for beautiful HTML test results.
* **Automatic Screenshot Capture:** Implemented a JUnit `TestWatcher` that automatically captures and attaches a screenshot to the report whenever a test fails.

---

## 📂 Project Structure (מבנה הפרויקט)

```text
BtlAutomationProject
├── src
│   ├── main
│   │   └── java
│   │       └── pages       # Page Object Classes (Locators & Methods)
│   │           ├── BasePage.java
│   │           ├── HomePage.java
│   │           ├── UnemploymentCalculatorPage.java
│   │           └── ...
│   └── test
│       └── java
│           └── tests       # Test Classes
│               ├── BaseTest.java  (Setup, Teardown, Reporting)
│               ├── BtlUnemploymentTest.java
│               ├── BtlBreadcrumbsTest.java
│               └── ...
├── target
│   └── BtlReport.html      # The generated test report
├── pom.xml                 # Maven dependencies
└── README.md
⚙️ Setup & Installation (התקנה והרצה)
Prerequisites
Java JDK 8 or higher installed.

Maven installed and configured.

Chrome Browser.

Installation
Clone the repository:

Bash
git clone [https://github.com/YOUR-USERNAME/OtomationProj.git](https://github.com/YOUR-USERNAME/OtomationProj.git)
Navigate to the project directory:

Bash
cd OtomationProj
Install dependencies:

Bash
mvn clean install
Running Tests
To run all tests using Maven:

Bash
mvn test
📸 Test Reports (דוחות ריצה)
After execution, a comprehensive HTML report is generated at: target/BtlReport.html

The report includes:

Pass/Fail status for each test.

Execution time.

Screenshots for failed tests.

Logs and error messages.
