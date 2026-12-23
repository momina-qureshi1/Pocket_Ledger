# PocketLedger

A simple and clean expense tracker app for Android. PocketLedger helps you record your income and expenses, see your total balance at a glance, and understand your spending through charts, statistics, and budgets.

| | |
|---|---|
| **Developed by** | Momina Qureshi |
| **Registration No.** | 242201080 |
| **Course** | Open Ended Android App Development Lab |
| **Instructor** | Uzair Hassan |
| **Semester** | 5th |

---

## Problem Statement

Many students and young people do not track where their money goes. They forget small expenses, lose track of their balance, and overspend. PocketLedger gives them one simple place to record every income and expense, see their balance instantly, and review their spending habits with charts, statistics, and a budget.

---

## Features

- **Home dashboard** showing total balance, total income, and total expenses
- **Add transactions** as either income or expense using the add transaction button
- **Recent transactions** list (RecyclerView) for quick access to your latest activity
- **Statistics with charts** to visualize income and spending
- **Budget** section to plan and track spending
- **Notifications** to keep you on track with your spending
- **API integration** [write what the API gives you, e.g. currency rates]
- **Dark mode and light mode** in Settings
- **Bottom navigation bar**: Home, Statistics, Add, Budget, Settings
- **Local data storage** with SQLite, so your data stays on your device

---

## App Screens

| Screen | Description |
|---|---|
| Home | Total balance, income and expense sections, add transaction button, recent transactions |
| Add Transaction | Enter an amount and save it as income or expense |
| Statistics | Charts and summary of income and expenses |
| Budget | Set and track your budget |
| Settings | Switch between dark and light mode |

### Screenshots

<!-- Add your screenshots here, for example: -->
<!-- ![Home](screenshots/home.png) -->

---

## Lab Requirements Checklist

| Requirement | How PocketLedger meets it |
|---|---|
| Minimum 3 screens | Home, Statistics, Add Transaction, Budget, Settings |
| Navigation | Bottom navigation bar |
| Data storage | SQLite database |
| List display | RecyclerView for recent transactions |
| User interaction | Add transaction form, buttons, and input fields |
| Advanced features | Notifications, charts, and API integration |
| Bonus: Dark mode (+2) | Dark and light theme switch in Settings |
| Bonus: REST API (+3) | [Confirm your API is a REST API and name it] |

---

## Tech Stack

- **Platform:** Android
- **IDE:** Android Studio
- **Language:** Java
- **UI:** XML
- **Database:** SQLite
- **Minimum SDK:** API 27 (Android 8.1)
- **Architecture:** Activity-based structure with a SQLiteOpenHelper class for database operations
- **API:** [API name]

---

## Database

PocketLedger stores all data locally in SQLite.

- **Table:** `transactions` [confirm your table name]
- **Columns:** id, amount, type (income or expense), category, date [confirm your columns]

The balance, income total, and expense total are calculated from the saved transactions.

---

## How to Run

1. Clone or download this repository.
2. Open the project in **Android Studio**.
3. Wait for Gradle to sync.
4. Connect an Android phone or start an emulator (Android 8.1 or higher).
5. Click **Run**.

You can also install the APK file directly on an Android phone.

---

## Challenges Faced

- Keeping the balance correct after every new transaction
- Showing the data in charts
- Setting up notifications and the API
- Making dark mode look good on every screen

---

## Future Improvements

- Cloud backup with Firebase
- Export reports to PDF or CSV
- Edit and delete transactions with a confirmation dialog
- Recurring transactions
- Multiple currencies

---

## Author

Momina Qureshi (242201080)
