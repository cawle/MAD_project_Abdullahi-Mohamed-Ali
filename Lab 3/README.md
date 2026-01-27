# Lab 3 – Calculator App (Android MAD)

## 📌 Overview
This lab implements a simple **Calculator Android application** using:
- **XML** for designing the calculator interface
- **Java** for handling button clicks, building expressions, and calculating results

The app displays:
- A **formula area** (user input)
- A **result area** (calculated output)

---

## 🎯 Objectives
- Design a calculator interface using `LinearLayout` and buttons
- Use `TextView` to display the formula and the result
- Handle multiple button click events using a common listener
- Build the expression using `StringBuilder`
- Evaluate the expression and display the correct result
- Handle invalid expressions safely

---

## 🛠 Tools & Technologies
- Android Studio
- Java
- XML Layout
- Android SDK / Emulator
- Expression evaluation using:
  - **Rhino JavaScript Engine** (default in this code)
  - **exp4j** (alternative option available in code)

---

## 📂 Project Structure (Important Files)


app/
└── src/
└── main/
├── java/my/edu/aiu/mythirdlab/
│ └── MainActivity.java
├── res/
│ ├── layout/
│ │ └── activity_main.xml
│ ├── drawable/
│ │ └── button_circular.xml (and other drawable resources)
│ └── values/
│ ├── colors.xml (calculator colors)
│ └── strings.xml
└── AndroidManifest.xml



---

## 📱 User Interface (activity_main.xml)
The calculator UI is made using:
- Parent `LinearLayout` (vertical)
- **Display Area**:
  - `TextView` for formula: `@+id/formulaTextView`
  - `TextView` for result: `@+id/resultTextView`
- **Button Pad Area**:
  - Multiple `Button`s for digits and operators:
    - Digits: `button_0` to `button_9`
    - Operators: `+`, `-`, `×`, `/`
    - Others: `C`, `.`, `=`, `^`, `()`

Buttons use a circular background:
- `android:background="@drawable/button_circular"`

---

## ⚙️ Main Logic (MainActivity.java)

### 1) UI Linking
The activity connects XML to Java using:
- `setContentView(R.layout.activity_main)`
- `findViewById(...)` to access TextViews and Buttons

### 2) Building the Formula
- Uses `StringBuilder formulaBuilder`
- Each button click appends its text to the formula
- Updates formula display using:
  - `formulaTextView.setText(formulaBuilder.toString())`

Special case:
- The `( )` button appends `"("` when clicked.

### 3) Clear Button
`C` clears:
- formula text
- result text

### 4) Evaluating the Expression
When `=` is pressed:
- If formula is empty → do nothing
- Otherwise, it evaluates using one of two methods:

#### ✅ Option A: Rhino (Default)
- `useRhino = true`
- Converts `×` to `*`
- Evaluates using Rhino JavaScript engine
- Shows integer result if whole number
- Shows "Invalid Calculation" if error happens

#### ✅ Option B: exp4j (Alternative)
- Set `useRhino = false`
- Converts `×` to `*`
- Uses `ExpressionBuilder` to evaluate

---

## ▶️ How to Run the App
1. Open the project in Android Studio
2. Start an Emulator (or connect a real Android phone)
3. Click **Run ▶**
4. Enter calculations using the buttons and press **=**

---

## ✅ Learning Outcomes
- Learned how to design a full calculator UI using XML layouts
- Learned how to handle many button clicks efficiently
- Understood how to build expressions using `StringBuilder`
- Practiced evaluating expressions using Rhino or exp4j
- Improved error handling using try/catch and user-friendly messages
