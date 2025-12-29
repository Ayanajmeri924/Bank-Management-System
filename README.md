
# Bank Management System (ATM Simulator)

A comprehensive Full-Stack Desktop Application built using **Java Swing** and **AWT** that simulates real-world ATM functionalities. The system provides a secure interface for users to manage bank accounts, perform transactions, and maintain data persistence via **MySQL** and **JDBC**.

## 🚀 Features
* **User Authentication:** Secure login using Card Number and PIN.
* **Multi-Step Registration:** A 3-page signup process capturing personal, additional, and account-specific details.
* **Banking Operations:**
    * **Deposit:** Add funds to the account with real-time database updates.
    * **Withdrawal:** Debit funds after checking for sufficient balance.
    * **Fast Cash:** Quick withdrawal of pre-defined amounts (Rs. 100, 500, etc.).
* **Account Management:**
    * **Balance Enquiry:** Real-time calculation of account balance from transaction history.
    * **PIN Change:** Securely update PIN across all database tables.
    * **Mini-Statement:** View the last few transactions in a formatted list.

## 🛠️ Tech Stack
* **Language:** Java (JDK 8+)
* **GUI Framework:** Java Swing, AWT
* **Database:** MySQL
* **Connectivity:** JDBC (Java Database Connectivity)
* **External Libraries:** `jcalendar` (for Date selection)

## 🏗️ Database Schema
The project utilizes a relational database named `bankmanagementsystem` with the following tables:
1. **signup:** Stores personal information from Page 1.
2. **signupTwo:** Stores additional details like Religion, Category, and PAN/Aadhar.
3. **signupThree:** Stores Account Type and selected banking services.
4. **login:** Manages authentication credentials (Card Number & PIN).
5. **bank:** Records all transaction history (Deposit/Withdrawal).

## ⚙️ How to Run

## Structure of file path
Bank-Management-System/
├── src/                      # All your .java files
│   └── bank/management/system/
│       ├── Conn.java
│       ├── Login.java
│       └── ... (other files)
├── icons/                    # All images (atm.jpg, logo.jpg)
├── lib/                      # External JAR files (MySQL Connector, JCalendar)
├── sql/                      # (Optional) Export your database schema .sql file
└── README.md                 # Project documentation
1. Clone the repository.
2. Import the `mysql-connector-java` JAR file into your project.
3. Update the database credentials in `Conn.java`.
4. Run `Login.java` to start the application.
