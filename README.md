# 🌐 Provider Portal Automation

[![Java](https://img.shields.io/badge/Java-11%2B-blue?logo=java&logoColor=white)](https://www.oracle.com/java/)  
[![Maven](https://img.shields.io/badge/Maven-Build-orange?logo=apachemaven&logoColor=white)](https://maven.apache.org/)  
[![TestNG](https://img.shields.io/badge/TestNG-Test%20Orchestration-lightgrey?logo=testng&logoColor=white)](https://testng.org/)  
[![Selenium](https://img.shields.io/badge/Selenium-Automation-brightgreen?logo=selenium&logoColor=white)](https://www.selenium.dev/)  
[![RestAssured](https://img.shields.io/badge/RestAssured-API%20Testing-teal)](https://rest-assured.io/)  
[![Allure](https://img.shields.io/badge/Allure-Reporting-purple?logo=allure&logoColor=white)](https://docs.qameta.io/allure/)

A **Java-based Test Automation Framework** built with modern tools and best practices.  
This project automates both **UI** and **API testing** while supporting **multi-environment configurations**.

---

## ✨ Features
- 🖥️ **UI Automation** with Selenium (Page Factory pattern)
- 🔗 **API Testing** with RestAssured
- 🧩 **Test Orchestration** with TestNG
- 📜 **Structured Logging** with Log4j2
- 📊 **Allure Reporting** for rich test reports
- 🎲 **Dynamic Test Data** generation with Java Faker
- 🌍 **Multi-Environment Support** (`dev`, `qa`, `uat`, `stage`, `prod`)

---

## 🗂️ Project Structure


A **Java-based Test Automation Framework** built with modern tools and best practices.  
This project automates both **UI** and **API testing** while supporting **multi-environment configurations**.

---

## ✨ Features
- 🖥️ **UI Automation** with Selenium (Page Factory pattern)  
- 🔗 **API Testing** with RestAssured  
- 📜 **Structured Logging** with Log4j2  
- 📊 **Allure Reporting** for rich test reports  
- 🎲 **Dynamic Test Data** generation with Java Faker  
- 🌍 **Multi-Environment Support** (`dev`, `qa`, `uat`, `stage`, `prod`)  

---

## 🗂️ Project Structure
```
src/
 ├── main/
 │   ├── java/com/automation/pages/       # Page Objects
 │   └── resources/
 │        ├── config-<env>.properties     # Environment configs
 │        └── log4j2.xml                  # Log4j configuration
 └── test/
     └── java/com/automation/tests/       # Test classes
```

---

## 🚀 Usage

### 🔧 Set Environment
```bash
-Denv=dev|qa|uat|stage|prod   # default: dev
```

### ▶️ Run Tests
```bash
mvn clean test -Denv=dev
```

### 📈 Generate Allure Report
```bash
allure serve target/allure-results
```

---

## 📋 Prerequisites
- ☕ Java **11+**  
- 🛠️ Apache Maven  
- 🌐 ChromeDriver (for Selenium UI tests)  
- 📊 Allure CLI (for reporting)  

---

## 🧪 Example
```bash
mvn clean test -Denv=qa
allure serve target/allure-results
```

---

## 📌 Notes
- Make sure **ChromeDriver** version matches your **local Chrome browser**.  
- Keep environment-specific configs updated in `/src/main/resources/`.  
- Reports are generated inside `target/allure-results`.  

---

## 📷 Sample Report (Allure)
![Allure Report Screenshot](https://allurereport.org/assets/img/allure-report.png)
