# Lab 5 – Book Management App (Android MAD)

## 📌 Overview
This lab implements a simple **Book Management Android application** that allows users to:
- Login into the application
- View a list of books
- Store and retrieve book data using SQLite
- Navigate between multiple activities

The application is built using **Java** and **XML layouts**.

---

## 🎯 Objectives
- Create a data model class for books
- Use SQLite to store book information locally
- Implement user login functionality
- Display a list of books in a separate activity
- Navigate between activities using Intents
- Organize code using multiple Java classes

---

## 🛠 Tools & Technologies
- Android Studio  
- Java  
- XML Layouts  
- SQLite Database  
- Android SDK / Emulator  

---

## 📂 Project Structure (Important Files)


app/
└── src/
└── main/
├── java/my/edu/aiu/
│ ├── Book.java
│ ├── BookDatabase.java
│ ├── BookList.java
---

## 📘 Java Classes Description

### 1) Book.java
- Model class that represents a **Book**
- Stores book-related data such as title and author
- Used to transfer book data between database and UI

---

### 2) BookDatabase.java
- Handles SQLite database operations
- Creates and manages the book table
- Provides methods to insert and retrieve book records

---

### 3) UserLogin.java
- Handles user login functionality
- Validates user input
- Navigates to the main screen after successful login

---

### 4) MainActivity.java
- Acts as the main menu or dashboard
- Controls navigation to other parts of the app
- Uses Intents to open the book list screen

---

### 5) BookList.java
- Displays the list of stored books
- Retrieves book data from `BookDatabase`
- Shows book information to the user in a structured format

---

## 📱 User Interface Layouts

### activity_user_login.xml
- Login screen UI
- Includes input fields and login button

### activity_main.xml
- Main application screen
- Provides access to book-related features

### activity_book_list.xml
- Displays list of books
- Used to show data retrieved from SQLite

---

## ▶️ Application Flow
1. User opens the app and sees the **Login screen**
2. After successful login, user is redirected to **MainActivity**
3. User navigates to **Book List screen**
4. App retrieves book data from SQLite and displays it
5. User can return or exit the application

---

## ✅ Learning Outcomes
- Learned how to create and use model classes in Android
- Understood SQLite database operations using helper classes
- Practiced activity-to-activity navigation using Intents
- Improved understanding of list-based data display
- Gained experience in structuring larger Android projects
