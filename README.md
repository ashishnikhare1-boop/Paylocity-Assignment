# Paylocity UI Automation Project - Java + Playwright + Cucumber

This is a simple UI automation project for the Paylocity Benefits Dashboard challenge.

## Covered scenarios

- Add Employee
- Edit Employee
- Delete Employee
- Benefit cost validation for the Add Employee flow

## Tech stack

- Java 17
- Maven
- Playwright for Java
- Cucumber
- JUnit Platform Suite Runner

## Prerequisites

Install these first:

- Java 17+
- Maven 3.9+

## How to run the project

### 1. Open the project

Open the folder in IntelliJ IDEA or VS Code.

### 2. Install Maven dependencies

From the project root:

```bash
mvn clean test-compile
```

### 3. Install Playwright browsers

Run:

```bash
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

### 4. Run the UI tests

Run all feature scenarios:

```bash
mvn test
```

### 5. View the Cucumber HTML report

After test execution, open:

```text
target/cucumber-report.html
```
