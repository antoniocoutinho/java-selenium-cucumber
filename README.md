# Java, Selenium and BDD project

An automation project using Java, Selenium WebDriver, and Cucumber BDD, created entirely with prompt engineering techniques, GitHub Copilot + GPT-4.1.

## 🔧 Requirements
- Java 11 or higher
- Maven

## 🚀 How to run
```bash
mvn clean test
```

## 📂 Project Structure
- `pages/`: Page Objects
- `tests/`: JUnit Tests
- `stepdefinitions/`: BDD Step Definitions
- `hooks/`: Setup and Teardown
- `features/`: Gherkin Scenarios
- `utils/`: Driver factory and utilities

## 🔍 Automated Scenario
1. Access the e-commerce site
2. Click on "Books"
3. Add the first book to the cart
4. Verify that the book appears in the cart
5. Screenshot (optional)

## 📦 Main Dependencies
- Selenium WebDriver
- Cucumber
- JUnit 5
- WebDriverManager

## 📄 Reports
After execution, a report will be generated at:
```
target/cucumber-report.html
```
