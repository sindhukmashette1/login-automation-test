# Login Automation Testing Project

## 📌 Project Overview
This project automates the testing of a login page using **Selenium WebDriver**, **TestNG**, and the **Page Object Model (POM)** design pattern.  

The goal is to validate different login scenarios, ensuring the reliability of the authentication system.

---

## ⚙️ Tools & Technologies
- **Java 17+**
- **Maven**
- **Selenium WebDriver 4.16**
- **TestNG**
- **ChromeDriver** (managed by WebDriverManager)
- **Page Object Model (POM)** design

---

## 🗂️ Project Structure
- `pom.xml` → Maven dependencies and build management
- `src/main/java/pages/LoginPage.java` → Page Object for the login page
- `src/test/java/tests/LoginTest.java` → TestNG test cases

---

## 🚀 Test Cases Implemented
1. **Login with valid credentials** – should log in successfully  
2. **Login with invalid credentials** – should display error message  
3. **Login with empty fields** – should display error message  
4. **Password masking toggle** – eye icon should show/hide password  

---

## ▶️ How to Run
1. Install **Java** (17 or above) and **Maven**  
2. Extract this project (`login-test.zip`)  
3. Open a terminal inside the folder and run:  
   ```bash
   mvn clean test
