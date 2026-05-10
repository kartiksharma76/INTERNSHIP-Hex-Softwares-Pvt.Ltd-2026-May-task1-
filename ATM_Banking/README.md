# ATM Banking System - Java + MySQL + Swing

## Project Structure
```
ATM_Banking/
├── src/
│   ├── Conn.java           → Database Connection
│   ├── Login.java          → Welcome/Login Screen
│   ├── Signup.java         → Page 1: Personal Details
│   ├── Signup2.java        → Page 2: Additional Details
│   ├── Signup3.java        → Page 3: Account Details
│   ├── Transactions.java   → ATM Machine UI (Main Menu)
│   ├── Deposit.java        → Deposit Money
│   ├── Withdrawal.java     → Cash Withdrawal
│   ├── FastCash.java       → Fast Cash (preset amounts)
│   ├── MiniStatement.java  → Transaction History
│   ├── BalanceEnquiry.java → Check Balance
│   ├── PinChange.java      → Change PIN
│   └── ATMHelper.java      → Shared ATM UI helper
└── sql/
    └── banking_db.sql      → Database Setup Script
```

## Prerequisites
- Java JDK 8 or above
- MySQL Server (running)
- MySQL Connector JAR: `mysql-connector-j-8.x.x.jar`

## Setup Steps

### Step 1: Database Setup
1. Open MySQL command line or MySQL Workbench
2. Run the SQL file:
   ```sql
   source /path/to/ATM_Banking/sql/banking_db.sql
   ```
   OR copy-paste contents into MySQL Workbench and execute.

### Step 2: Configure Database Password
Open `src/Conn.java` and update:
```java
c = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/banking_system",
    "root",     // ← Your MySQL username
    "root"      // ← Your MySQL password
);
```

### Step 3: Download MySQL Connector
Download from: https://dev.mysql.com/downloads/connector/j/
File: `mysql-connector-j-8.x.x.jar`

### Step 4: Compile
```bash
# Windows
javac -cp .;mysql-connector-j-8.x.x.jar src/*.java

# Linux/Mac
javac -cp .:mysql-connector-j-8.x.x.jar src/*.java
```

### Step 5: Run
```bash
# Windows
java -cp .;mysql-connector-j-8.x.x.jar src.Login

# Linux/Mac
java -cp .:mysql-connector-j-8.x.x.jar src.Login
```

## Features (as per screenshots)

### Login Screen
- Enter Card No and PIN to Sign In
- Clear button to reset fields
- Sign Up to create new account

### Sign Up (3 Pages)
- **Page 1**: Name, DOB, Gender, Email, Address etc.
- **Page 2**: Religion, Category, Income, PAN, Aadhar etc.
- **Page 3**: Account Type, Auto-generated Card No & PIN, Services

### ATM Transactions (after login)
- **Deposit** – Add money to account
- **Cash Withdrawal** – Withdraw with balance check
- **Fast Cash** – Quick preset amounts (100, 500, 1000, 2000, 5000, 10000)
- **Mini Statement** – Show transaction history + balance
- **Balance Enquiry** – Check current balance
- **PIN Change** – Update your 4-digit PIN
- **Exit** – Logout

## Notes
- Card number and PIN are auto-generated at signup
- Withdrawal prevents overdraft (checks balance first)
- Withdrawal amounts must be multiples of Rs 100
- All transactions stored in MySQL with timestamp
