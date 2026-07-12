<div align="center">

# 🏦 ATM Banking System
### **Desktop Banking Simulation using Java Swing & MySQL**

*A secure desktop-based ATM Banking application built with Java Swing, JDBC, and MySQL, simulating real-world ATM operations including account creation, deposits, withdrawals, balance enquiry, transaction history, PIN management, and receipt generation.*

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk)
![Swing](https://img.shields.io/badge/Java-Swing-orange?style=for-the-badge)
![AWT](https://img.shields.io/badge/Java-AWT-blue?style=for-the-badge)
![JDBC](https://img.shields.io/badge/JDBC-Database-success?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql)

---

### 💳 Secure Banking • Fast Transactions • Smart Management

</div>

---

# 📖 Overview

The **ATM Banking System** is a desktop-based banking simulation designed to replicate the core functionalities of a real Automated Teller Machine (ATM).

Developed using **Java Swing**, **AWT**, **JDBC**, and **MySQL**, the application provides a secure banking experience with multi-stage customer registration, authentication, deposits, withdrawals, balance enquiries, mini-statements, PIN management, and transaction receipts.

The project demonstrates Java desktop application development, database connectivity, event-driven programming, and object-oriented design principles.

---

# ✨ Core Features

---

# 🔐 Secure Authentication

Protect user accounts with secure login.

### Features

- 16-Digit Card Login
- 4-Digit PIN Verification
- Secure Authentication
- Invalid Login Detection
- Session Management

---

# 📝 Customer Registration

Three-step account creation process.

### Step 1 – Personal Details

- Full Name
- Date of Birth
- Gender
- Email
- Marital Status
- Address

---

### Step 2 – Additional Information

- Religion
- Category
- Income
- Education
- Occupation
- PAN Number
- Aadhaar Number
- Senior Citizen Status

---

### Step 3 – Account Configuration

- Savings Account
- Current Account
- Fixed Deposit
- Recurring Deposit
- ATM Card Selection
- Mobile Banking
- Internet Banking
- Email Alerts
- Auto-generated Card Number
- Auto-generated PIN

---

# 💰 Banking Operations

Complete ATM transaction support.

Features

- Deposit Money
- Withdraw Cash
- Fast Cash
- Balance Enquiry
- Mini Statement
- PIN Change
- Transaction Receipt

---

# ⚡ Fast Cash

Withdraw preset amounts instantly.

Available amounts

- ₹100
- ₹500
- ₹1000
- ₹2000
- ₹5000
- ₹10000

---

# 📊 Transaction History

View detailed account activity.

Includes

- Deposit History
- Withdrawal History
- Transaction Date
- Transaction Time
- Available Balance
- Mini Statement

---

# 🧾 Receipt Generation

Automatically generates transaction receipts.

Receipt includes

- Transaction ID
- Card Number
- Transaction Type
- Amount
- Date & Time
- Remaining Balance

---

# 🔒 Security Features

Enterprise-inspired banking security.

Features

- Card Number Validation
- PIN Verification
- Random Card Generation
- Secure PIN Generation
- Balance Validation
- Overdraft Protection
- Database Integrity
- Foreign Key Relationships

---

# 🛠 Technology Stack

| Category | Technology |
|-----------|------------|
| Language | Java |
| UI Framework | Java Swing |
| GUI Library | Java AWT |
| Database Connectivity | JDBC |
| Database | MySQL |
| Driver | MySQL Connector/J 8.4 |
| IDE | Eclipse / IntelliJ IDEA / NetBeans |

---

# 📂 Project Structure

```text
ATM_Banking_System/
│
├── ATM_Banking/
│
│   ├── lib/
│   │   └── mysql-connector-j.jar
│   │
│   ├── sql/
│   │   └── banking_db.sql
│   │
│   ├── src/
│   │
│   │   ├── Login.java
│   │   ├── Signup.java
│   │   ├── Signup2.java
│   │   ├── Signup3.java
│   │   ├── Transactions.java
│   │   ├── Deposit.java
│   │   ├── Withdrawal.java
│   │   ├── FastCash.java
│   │   ├── BalanceEnquiry.java
│   │   ├── MiniStatement.java
│   │   ├── Receipt.java
│   │   ├── PinChange.java
│   │   ├── Conn.java
│   │   └── ATMHelper.java
│
└── Run_ATM.bat
```

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/yourusername/ATM-Banking-System.git
```

---

# 🗄 Database Setup

Create and initialize the database.

```sql
SOURCE banking_db.sql;
```

---

# ⚙ Configure Database

Update **Conn.java**

```java
String url = "jdbc:mysql://localhost:3306/banking_system";

String username = "root";

String password = "your_password";
```

---

# ▶ Compile Project

```bash
javac -d ATM_Banking/bin \
-cp "ATM_Banking/lib/mysql-connector-j.jar" \
ATM_Banking/src/src/*.java
```

---

# ▶ Run Application

Using CLI

```bash
java -cp "ATM_Banking/bin;ATM_Banking/lib/mysql-connector-j.jar" src.Login
```

Or simply execute

```
Run_ATM.bat
```

---

# 💳 Application Workflow

```text
Login
   │
   ▼
Authentication
   │
   ▼
ATM Dashboard
   │
   ├── Deposit
   ├── Withdrawal
   ├── Fast Cash
   ├── Balance Enquiry
   ├── Mini Statement
   ├── PIN Change
   └── Exit
```

---

# 💰 Banking Modules

### Account Management

- User Registration
- Login
- Card Generation
- PIN Generation

---

### Transactions

- Deposit
- Withdraw
- Fast Cash
- Balance Enquiry

---

### Statements

- Mini Statement
- Transaction History
- Printable Receipt

---

### Security

- PIN Change
- Account Validation
- Balance Verification

---

# 📈 Future Enhancements

Upcoming features

- 🌐 Online Banking Portal
- 📱 Android Banking App
- 🔔 SMS Notifications
- 📧 Email Alerts
- 💳 Credit Card Module
- 💸 UPI Payments
- 🏦 Fund Transfer
- 👤 Admin Dashboard
- 📊 Banking Analytics
- ☁ Cloud Database
- 🔐 OTP Verification
- 👆 Biometric Authentication
- 📄 PDF Statements
- 🌍 Multi-Language Support

---

# 🎯 Learning Outcomes

This project demonstrates

- Java Swing Development
- Java AWT
- Event-Driven Programming
- JDBC Connectivity
- MySQL Database Integration
- CRUD Operations
- Desktop Application Development
- Object-Oriented Programming
- Banking System Design
- Exception Handling

---

# 🤝 Contributing

Contributions are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Push your branch.
5. Open a Pull Request.

---

# 📜 License

Licensed under the **MIT License**.

---

<div align="center">

## ⭐ Support This Project

If you found this project helpful, consider giving it a **⭐ Star** on GitHub.

Your support motivates future development and helps others discover the project.

---

# 🏦 ATM Banking System

### **Secure Banking. Smart Transactions. Seamless Experience.**

Built with ❤️ using **Java • Swing • AWT • JDBC • MySQL**

</div>
