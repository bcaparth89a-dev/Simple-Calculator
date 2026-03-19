# 🧮 Modular Calculator (Java Swing)

## 🚀 Project Overview

This project is a **professional modular calculator** built using **Java Swing**, designed with a clean architecture and enhanced user experience.

Unlike basic calculators, this project focuses on:

* Structured code (UI → Service → Logic separation)
* Keyboard interaction support
* Modern UI styling
* Scalable design for future upgrades (scientific functions, history, etc.)

---

## ✨ Features

### 🔢 Core Functionality

* Basic arithmetic operations:

  * Addition (+)
  * Subtraction (-)
  * Multiplication (*)
  * Division (/)
  * Modulus (%)
* Real-time calculation
* Error handling for invalid inputs

---

### 🎨 UI Features

* Modern dark theme interface
* Clean grid-based button layout
* Styled display screen
* Responsive button interactions

---

### ⌨️ Keyboard Support (Advanced Feature 🔥)

The calculator supports full keyboard input using **Key Bindings (industry-level approach)**:

| Key       | Action                |
| --------- | --------------------- |
| 0–9       | Input numbers         |
| + - * / % | Operators             |
| Enter     | Calculate result      |
| Backspace | Delete last character |
| C / Esc   | Clear display         |
| .         | Decimal input         |

---

### 🧠 Architecture (Professional Design)

The project follows a modular layered structure:

```
UI Layer (CalculatorUI.java)
        ↓
Service Layer (CalculatorService.java)
        ↓
Logic Layer (ExpressionEvaluator.java)
```

#### 📌 Explanation:

* **UI Layer** → Handles user interaction and display
* **Service Layer** → Processes input and manages logic flow
* **Logic Layer** → Performs actual calculations

---

## 🛠️ Technologies Used

| Technology    | Purpose                 |
| ------------- | ----------------------- |
| Java          | Core programming        |
| Java Swing    | GUI development         |
| IntelliJ IDEA | Development environment |
| Git & GitHub  | Version control         |

---

## 📂 Project Structure

```
calculator/
│
├── Main.java
├── ui/
│   └── CalculatorUI.java
├── service/
│   └── CalculatorService.java
└── utils/
    └── ExpressionEvaluator.java
```

---

## ▶️ How to Run

### 🔹 Option 1: Run via IDE

1. Open project in IntelliJ IDEA
2. Run `Main.java`

---

### 🔹 Option 2: Run via Terminal

```bash
javac Main.java ui/CalculatorUI.java service/CalculatorService.java utils/ExpressionEvaluator.java
java Main
```

---

## 🧪 Example Usage

Input:

```
12 + 5 * 2
```

Output:

```
22
```

---

## 🎯 Learning Objectives

This project helped in understanding:

* Java Swing GUI design
* Event handling in Java
* Clean code architecture
* Keyboard interaction using Key Bindings
* Stack-based expression evaluation
* Real-world project structuring

---

## 🚀 Future Enhancements

Planned upgrades for next versions:

* Scientific calculator (sin, cos, tan, log)
* Degree/Radian mode
* Calculation history panel
* Advanced UI (CASIO-style design)
* Keyboard shortcuts UI hints
* Sound effects & animations

---

## 💡 Key Highlight

> This project demonstrates how to build a **clean, scalable, and user-friendly desktop application** using Java, following real-world development practices.

---

## 👨‍💻 Author

Developed as part of a **Java learning journey and project-based practice**.

---

## ⭐ Support

If you like this project, feel free to:

* ⭐ Star the repository
* 🔁 Share it
* 💬 Give feedback

---

## 📌 Note

This project is built using **Java 23 compatible approach (no deprecated ScriptEngine)** ensuring future-proof development.

---
