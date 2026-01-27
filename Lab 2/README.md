# Lab 2 – Splash Screen and Login Validation (Android MAD)

## 📌 Overview
This lab demonstrates a simple Android application with:
1) A **Splash Screen** (branding screen)
2) A **Login Screen** with basic input validation and simulated authentication

The app is built using **Java** for logic and **XML** for UI layouts.

---

## 🎯 Objectives
- Create and display a **Splash Activity** using a separate XML layout
- Build a **Login UI** using `EditText` and `Button`
- Connect UI elements to Java using `findViewById()`
- Handle button click events using `setOnClickListener()`
- Validate user inputs and show messages using `Toast`

---

## 🛠 Tools & Technologies
- Android Studio
- Java
- XML (UI Layout)
- Android SDK / Emulator

---

## 📂 Project Structure (Important Files)
app/
└── src/
└── main/
├── java/my/edu/aiu/mysecondlab/
│ ├── MainActivity.java
│ └── splash.java
├── res/
│ ├── layout/
│ │ ├── activity_main.xml
│ │ └── activity_splash.xml
│ └── drawable/
│ ├── bg.png (or bg)
│ ├── splash.png (or splash)
│ ├── iot_logo.png (or iot_logo)
│ └── login.png (or login)
└── AndroidManifest.xml

---

## 📱 App Screens

### 1) Splash Screen (`splash.java` + `activity_splash.xml`)
**Purpose:** Show a full-screen background image with logo and app name.

**UI elements used:**
- `ImageView` for background
- Overlay `View` (semi-transparent) for readability
- `ImageView` for logo (initially invisible)
- `TextView` for app name (initially invisible)

**Logic file:** `splash.java`  
- Uses `EdgeToEdge.enable(this)`
- Applies window insets using `ViewCompat.setOnApplyWindowInsetsListener`

---

### 2) Login Screen (`MainActivity.java` + `activity_main.xml`)
**Purpose:** Allow user to enter username and password and validate them.

**UI elements used:**
- `EditText` for Username (`@+id/username`)
- `EditText` for Password (`@+id/pass`)
- `Button` for Login (`@+id/button_login`)
- Background and logo `ImageView`

**Login validation logic (simulated authentication):**
- If username/password is empty → shows Toast:  
  `"Please enter both username and password"`
- If username = `cawle` AND password = `12345678` → shows Toast:  
  `"Login Successful!"`
- Otherwise → shows Toast:  
  `"Invalid username or password"`

---

## ✅ How It Works (Step-by-Step)
1. App starts with a **Splash Activity** (design in `activity_splash.xml`)
2. Login screen is controlled by `MainActivity.java`
3. User enters username + password
4. On Login button click:
   - Inputs are checked for empty fields
   - Credentials are compared with predefined values
   - App shows a result message using `Toast`

---

## ▶️ How to Run the App
1. Open the project in Android Studio
2. Start an Emulator (or connect a physical Android phone)
3. Click **Run ▶**
4. The app launches and shows the splash/login screens

---

## ✅ Learning Outcomes
- Understood how to use multiple Activities (Splash + Login)
- Learned UI design using ConstraintLayout and XML
- Connected UI to Java using `findViewById()`
- Practiced event handling using `setOnClickListener()`
- Used `Toast` messages for user feedback
- Implemented simple validation and simulated login checking

