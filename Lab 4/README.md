# Lab 4 – RegisLog (SQLite Registration & Login App)

## 📌 Overview
This lab builds an Android application called **RegisLog** that supports:
- **User Registration** (store user data in SQLite)
- **User Login** (verify credentials using SQLite)
- **Main Screen** (display user info)
- **Logout** (return to Login screen)

The app uses **Java** for logic and **XML** for UI design.

---

## 🎯 Objectives
- Create a local database using `SQLiteOpenHelper`
- Create a `users` table with **unique username and email**
- Register a new user and store data in SQLite
- Validate registration form inputs (email format, password length, etc.)
- Login using SQLite credential checking
- Pass data between Activities using `Intent`
- Display user info after login and implement logout

---

## 🛠 Tools & Technologies
- Android Studio
- Java
- XML Layouts
- SQLite (local database)
- Material `TextInputLayout` (used in Login and Registration layouts)

---

## 📂 Project Structure (Important Files)


app/
└── src/
└── main/
├── java/com/example/regislog/
│ ├── DatabaseHelper.java
│ ├── LoginActivity.java
│ ├── RegistrationActivity.java
│ └── MainActivity.java
├── res/layout/
│ ├── activity_login.xml
│ ├── activity_registration.xml
│ └── activity_main.xml
└── AndroidManifest.xml


---

## 🧠 Database Design (DatabaseHelper.java)

### Database Info
- **Database Name:** `RegisLogDB`
- **Table Name:** `users`

### Table Columns
- `id` (INTEGER, Primary Key, Auto Increment)
- `username` (TEXT, UNIQUE, NOT NULL)
- `email` (TEXT, UNIQUE, NOT NULL)
- `password` (TEXT, NOT NULL)

### Key Methods
- `registerUser(username, email, password)`
  - Inserts a new user into SQLite
- `checkUsername(username)`
  - Checks if username already exists
- `checkEmail(email)`
  - Checks if email already exists
- `loginUser(username, password)`
  - Validates login credentials
- `getUserEmail(username)`
  - Gets email for a username (used in MainActivity)

---

## 📱 App Screens & Flow

### 1) Login Screen (`LoginActivity`)
**Layout:** `activity_login.xml`

**Features**
- Username + Password input
- Login button
- Link to Registration screen

**Logic**
- Checks empty fields
- Calls `databaseHelper.loginUser(username, password)`
- If success → open MainActivity and send username using Intent extra:
  - `intent.putExtra("USERNAME", username)`

---

### 2) Registration Screen (`RegistrationActivity`)
**Layout:** `activity_registration.xml`

**Features**
- Username, Email, Password, Confirm Password
- Register button
- Link back to Login screen

**Validations**
- All fields must be filled
- Username length ≥ 3
- Email must be valid format
- Password length ≥ 6
- Password must match Confirm Password
- Username must not already exist (`checkUsername`)
- Email must not already exist (`checkEmail`)

If registration succeeds → shows Toast and returns to Login.

---

### 3) Main Screen (`MainActivity`)
**Layout:** `activity_main.xml`

**Features**
- Welcome Text
- Shows:
  - Username (received from Intent)
  - Email (loaded from SQLite using `getUserEmail(username)`)
- Logout button

---

### 4) Logout
- Logout button opens LoginActivity again and finishes MainActivity.

---

## ▶️ How to Run the App
1. Open the project in Android Studio
2. Run the app using Emulator or Android phone
3. Register a new account
4. Login with registered credentials
5. View user information on the main screen
6. Logout to return to login page

---

## ✅ Learning Outcomes
- Learned how to use SQLite in Android using `SQLiteOpenHelper`
- Created a table with unique constraints (username, email)
- Implemented registration with strong validation
- Implemented login verification using database queries
- Practiced navigation between activities using Intent
- Displayed user data using TextViews after login
- Implemented logout functionality
