# 📱 Appium Mobile Calculator Automation (Maven + POM)

A basic calculator app is automated using **Appium** on an Android emulator powered by Android Studio.

This project follows the **Page Object Model (POM)** design pattern and validates core calculator operations.

---

## 🚀 Features

* Automates Google Calculator APK
* Uses Appium 2 for mobile automation
* Implements Page Object Model (POM)
* Validates:

  * Addition
  * Subtraction
  * Multiplication
  * Division
* Generates Allure Reports

---

## 🧪 Test Scenarios

* Sum → `7 + 3 = 10`
* Subtraction → `10 - 4 = 6`
* Multiplication → `5 × 6 = 30`
* Division → `20 ÷ 4 = 5`

---

## 🛠️ Tech Stack

* **Automation Tool:** Appium 2
* **Framework:** Selenium WebDriver
* **Language:** Java 21
* **Build Tool:** Maven
* **Test Runner:** TestNG
* **Reporting:** Allure
* **IDE:** Android Studio / IntelliJ IDEA

---

## 📁 Project Structure

```
src/
└── test/
    ├── java/
    │   ├── Setup.java
    │   ├── CalcScreen.java
    │   └── TestRunner.java
    └── resources/
        └── suite.xml
```

---

## ⚙️ Prerequisites

Make sure the following are installed:

* Java 21
* Android Studio
* Android Emulator
* Android SDK (platform-tools)
* Node.js & npm
* Appium 2
* Maven

---

## 🔍 Verify Setup

### Check Java

```bash
java -version
javac -version
```

### Check ADB

```bash
adb devices
```

---

## 📦 Install Appium

```bash
npm install -g appium
appium driver install uiautomator2
```

Verify:

```bash
appium -v
```

---

## 📱 Start Emulator

1. Open Android Studio
2. Go to **Device Manager**
3. Start emulator
4. Wait until fully booted

---

## 🔗 Verify Device

```bash
adb devices
```

Expected:

```
emulator-5554   device
```

---

## ▶️ Start Appium Server

```bash
appium -p 4725
```

---

## 🔍 Appium Inspector (Optional)

**Server URL:**

```
http://127.0.0.1:4725
```

**Capabilities:**

```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:deviceName": "emulator-5554",
  "appium:udid": "emulator-5554",
  "appium:appPackage": "com.google.android.calculator",
  "appium:appActivity": "com.android.calculator2.Calculator",
  "appium:app": "/Users/yourname/IdeaProjects/Mobile-Calculator-Automation/calculator.apk"
}
```

---

## ▶️ How to Run the Project

### Step 1: Clone

```bash
git clone <repo-url>
cd Mobile-Calculator-Automation
```

### Step 2: Run Tests

```bash
mvn clean test
```

---

## 📊 Test Reports

### Maven Test Report

```bash
open target/surefire-reports/index.html
```

---

## 📈 Allure Report

```bash
mvn allure:serve
```

OR

```bash
mvn allure:report
```

---

## 🧹 Clean Project

```bash
mvn clean
```

---

## ⚠️ Important Notes

* Appium server port must match your code (`4725`)
* Emulator must be running before execution
* APK path must be correct (absolute path)
* Ensure correct Android version in `Setup.java`

---

## 🛠️ Troubleshooting

### ❌ Appium not found

```bash
npm install -g appium
```

---

### ❌ adb not found

Add Android SDK `platform-tools` to PATH

---

### ❌ Cannot connect to Appium

* Check Appium server is running
* Verify port (`4725`)
* Ensure emulator is running

---

### ❌ NoClassDefFoundError (Selenium)

Run:

```bash
mvn clean test -U
```

---

## 💻 Execution Result
![img.png](img.png)

---

## 📊 Allure Report
![img_1.png](img_1.png)
![img_2.png](img_2.png)

---

## 👨‍💻 Author

This project demonstrates mobile automation using Appium with Page Object Model and Maven.
