# 🏦 Smart Banking System

## 📌 Project Description

The Mini Banking System is a console-based Java application that performs basic banking operations.  
It allows users to create accounts, deposit money, withdraw money with a minimum balance condition, search for accounts, display all accounts, and store account details in a file.

This application uses Object-Oriented Programming concepts and file handling in Java.

---

## 🎯 Implemented Requirements

The following requirements are implemented in the code:

- ✔ Create Account class with Account Number, Name, and Balance
- ✔ Deposit amount
- ✔ Withdraw amount
- ✔ Check minimum balance condition (₹1000)
- ✔ Store account details in file
- ✔ Read account details from file
- ✔ Search account by account number

---

## 🏗️ Project Structure

```
bankingapp/
│
├── Account.java
├── Bank.java
└── BankingApplication.java
```

---

## 🧠 Class Details

### 1️⃣ Account Class

Contains:
- `accountNumber`
- `holderName`
- `balance`
- `MINIMUM_BALANCE = 1000.0`

Methods:
- `deposit(double amount)`
- `withdraw(double amount)`
- `serialize()`
- `deserialize(String data)`
- `toString()`
- Getter methods

Minimum balance rule:
- Balance cannot go below ₹1000 during withdrawal.
- If initial balance is less than ₹1000, it is automatically set to ₹1000.

---

### 2️⃣ Bank Class

Uses:
```
Map<Integer, Account> accounts = new HashMap<>();
```

Functions:
- Create account
- Find account by number
- Display all accounts
- Save data to file
- Load data from file

Data file used:
```
bankdata.txt
```

---

### 3️⃣ BankingApplication Class

- Contains main method
- Displays menu
- Handles user input
- Calls Bank class methods
- Loads data at startup
- Saves data before exit

---

## 📂 Data Storage Format

Account data is stored in:

```
bankdata.txt
```

Format used:

```
accountNumber|holderName|balance
```

Example:

```
101|Jaswanth|5000.0
102|Rahul|3000.0
```

---

## 🖥️ Application Menu

```
===== SMART BANK MENU =====
1. Open Account
2. Deposit
3. Withdraw
4. Search Account
5. Display All
6. Save & Exit
```

---

## ▶️ How to Run

### Step 1: Compile

```
javac bankingapp/*.java
```

### Step 2: Run

```
java bankingapp.BankingApplication
```

---

## 🔐 Business Rules in Code

- Minimum balance required: ₹1000
- Deposit amount must be greater than 0
- Withdrawal amount must be greater than 0
- Withdrawal should not reduce balance below ₹1000
- Duplicate account numbers are not allowed

---

## 📌 Technologies Used

- Java
- HashMap (Java Collections Framework)
- BufferedReader
- BufferedWriter
- Scanner
- File I/O

---

## 👨‍💻 Author

Mini Banking System  
Console-based Java project
