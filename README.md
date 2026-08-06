# 🚀 Enterprise Web Automation Framework (Selenium Java + TestNG)

[![TestNG Suite](https://github.com/YOUR_USERNAME/YOUR_REPOSITORY_NAME/actions/workflows/maven-tests.yml/badge.svg)](https://github.com/YOUR_USERNAME/YOUR_REPOSITORY_NAME/actions/workflows/maven-tests.yml)
[![Java Version](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![Selenium Version](https://img.shields.io/badge/Selenium-4.21.0-green.svg)](https://www.selenium.dev/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

---

## 📌 Executive Summary

This is an **enterprise-grade, high-performance Test Automation Framework** built using **Selenium WebDriver (Java)**, **TestNG**, and the **Page Object Model (POM)** design pattern.

Engineered for high-volume execution, scalability, and seamless integration with modern CI/CD pipelines, this framework features **thread-safe parallel execution**, **dynamic wait strategies**, **data-driven testing via Apache POI**, and **custom Extent HTML reporting** complete with automated failure screenshot captures.

---

## 🌟 Key Features & Architecture Highlights

* **Thread-Safe Parallel Execution:** Implements Java `ThreadLocal` wrappers for `WebDriver` and `SoftAssert` instances to ensure isolated execution across multi-threaded runs without thread collisions.
* **Page Object Model (POM) Design Pattern:** Strict encapsulation of UI locators and actions away from test scripts to maximize code reusability and simplify maintenance.
* **Data-Driven Execution:** Integrated TestNG `@DataProvider` backed by **Apache POI** to parse `.xlsx` Excel spreadsheets and run tests with parameter sets concurrently.
* **Resilient Interaction Engine:** Custom action wrappers utilizing **Explicit & Fluent Waits** alongside JavaScript execution fallbacks to eliminate element interception errors and UI flakiness.
* **Dual Assertion Strategy:** Supports both **Hard Assertions** for critical path validations and **Soft Assertions** (`SoftAssert`) for multi-point UI verification without halting test execution prematurely.
* **Rich HTML Visual Reporting:** Configured custom TestNG listeners (`ITestListener`) with **Extent Reports** to automatically log execution steps, generate dashboards, and capture Base64 screenshots on failure.
* **Flaky Test Management:** Built-in automatic retry mechanism using `IRetryAnalyzer` to rerun transient test failures.
* **CI/CD Readiness:** Fully equipped with a **GitHub Actions** workflow that executes headless Chrome test suites on push, pull requests, or manual triggers.

---

## 🛠️ Tech Stack

| Category | Technology / Library |
| :--- | :--- |
| **Language** | Java 17 |
| **Automation Core** | Selenium WebDriver (v4.21.0) |
| **Test Runner** | TestNG (v7.10.2) |
| **Build Tool** | Apache Maven |
| **Design Pattern** | Page Object Model (POM) |
| **Reporting** | Extent Reports Spark (v5.1.1) |
| **Data Parsing** | Apache POI (v5.2.5) |
| **CI/CD Pipeline** | GitHub Actions |

---

## 📂 Project Structure

```text
selenium-pom-enterprise-testng/
 ├── .github/
 │    └── workflows/
 │         └── maven-tests.yml        # GitHub Actions CI/CD Pipeline Configuration
 ├── reports/                         # Generated Extent HTML Execution Reports
 ├── src/
 │    └── test/
 │         ├── java/
 │         │    └── com/framework/
 │         │         ├── listeners/   # Extent Report Listeners & Retry Analyzers
 │         │         ├── pages/       # POM Encapsulated Page Objects & Base Page
 │         │         ├── tests/       # Base Test Setup & Functional Test Suites
 │         │         └── utils/       # Apache POI Excel Reader Utilities
 │         └── resources/
 │              ├── testng.xml        # TestNG Parallel Execution Suite Rules
 │              └── TestData.xlsx     # Data-Driven Testing Excel Dataset
 ├── .gitignore                       # Git exclusion file
 ├── pom.xml                          # Maven Dependencies & Build Configuration
 └── README.md                        # Framework Documentation