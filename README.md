# 🍴 Shri Balaji Tiffins Management System
**Developer:** Nishanshu Deshmukh (Final Year CSE)

### 🚀 Project Overview
A Java-based backend application developed to automate tiffin service operations like menu management and billing. This project demonstrates core JDBC concepts and Oracle 11g database integration.

### ✨ Key Features
* **Full CRUD Operations:** Add, Update, View, and Delete tiffin items from the database.
* **Automated Billing:** Generates invoices with built-in 5% GST calculation.
* **Data Persistence:** Integrated with Oracle 11g for secure and permanent data storage.
* **Sales Records:** Automatically logs every transaction in a DailySales.txt file.

### 🛠️ Tech Stack
* **Language:** Java (JDK 21)
* **Database:** Oracle 11g
* **Driver:** JDBC (OJDBC11)

### 💻 How to Run
1. Make sure Oracle DB is running and the tiffin_menu table is created.
2. Compile: javac -cp ".;ojdbc11-23.26.1.0.0.jar" VegTiffinSystem.java
3. Run: java -cp ".;ojdbc11-23.26.1.0.0.jar" VegTiffinSystem
