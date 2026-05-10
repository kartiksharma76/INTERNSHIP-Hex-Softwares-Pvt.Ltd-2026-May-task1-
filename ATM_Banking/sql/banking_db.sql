-- ============================================
-- ATM Banking System - Database Setup
-- Run this file in MySQL first
-- ============================================

CREATE DATABASE IF NOT EXISTS banking_system;
USE banking_system;

-- Signup Table (Personal Details - Page 1)
CREATE TABLE IF NOT EXISTS signup (
    form_no VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    father_name VARCHAR(100),
    dob VARCHAR(20),
    gender VARCHAR(10),
    email VARCHAR(100),
    marital_status VARCHAR(20),
    address VARCHAR(200),
    city VARCHAR(50),
    pin_code VARCHAR(10),
    state VARCHAR(50)
);

-- Signup2 Table (Additional Details - Page 2)
CREATE TABLE IF NOT EXISTS signup2 (
    form_no VARCHAR(20) PRIMARY KEY,
    religion VARCHAR(50),
    category VARCHAR(50),
    income VARCHAR(50),
    education VARCHAR(50),
    occupation VARCHAR(50),
    pan_number VARCHAR(20),
    aadhar_number VARCHAR(20),
    senior_citizen VARCHAR(5),
    existing_account VARCHAR(5),
    FOREIGN KEY (form_no) REFERENCES signup(form_no)
);

-- Signup3 Table (Account Details - Page 3)
CREATE TABLE IF NOT EXISTS signup3 (
    form_no VARCHAR(20) PRIMARY KEY,
    account_type VARCHAR(50),
    card_number VARCHAR(20) UNIQUE,
    pin VARCHAR(10),
    facility VARCHAR(200),
    FOREIGN KEY (form_no) REFERENCES signup(form_no)
);

-- Bank Account Table (Transactions)
CREATE TABLE IF NOT EXISTS bank_account (
    id INT AUTO_INCREMENT PRIMARY KEY,
    form_no VARCHAR(20),
    card_number VARCHAR(20),
    transaction_type VARCHAR(20),
    amount DOUBLE,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (form_no) REFERENCES signup(form_no)
);

-- Insert sample data for testing
-- (Will be auto-created when user signs up)

SELECT 'Database setup complete!' AS Status;
