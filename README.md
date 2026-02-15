# Smart Expense Tracker

> A complete Java console application for managing personal expenses with persistent file storage.

![Java](https://img.shields.io/badge/Java-8+-orange?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)
![Status](https://img.shields.io/badge/Status-Active-brightgreen?style=flat-square)

## 📋 Table of Contents

- [Features](#features)
- [Project Structure](#project-structure)
- [Class Descriptions](#class-descriptions)
- [Menu Options](#menu-options)
- [Getting Started](#getting-started)
- [How to Run](#how-to-run)
- [Date Format](#date-format)
- [File Storage](#file-storage)
- [Data Types Used](#data-types-used)
- [Example Usage](#example-usage)
- [Requirements](#requirements)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

✅ **Menu-Driven Interface** - User-friendly console menu with 7 options
✅ **Add Expenses** - Record expenses with amount, category, and date
✅ **View All Expenses** - Display all recorded expenses in a formatted list
✅ **Calculate Totals** - View total expenses and expense count
✅ **Category-wise Summary** - See breakdown of expenses by category using HashMap
✅ **Search by Date** - Filter and view expenses for a specific date
✅ **Delete Expenses** - Remove expenses from the record
✅ **File Persistence** - Automatic save/load from `expenses.txt`
✅ **Data Validation** - Input validation for amounts and dates
✅ **Clean UI** - Formatted output with separators and clear sections

## 📁 Project Structure

```
Smart Expense Tracker/
├── src/
│   ├── Expense.java              # Data model for expenses
│   ├── ExpenseManager.java       # Business logic & file handling  
│   └── SmartExpenseTracker.java  # Main application & menu interface
├── bin/                          # Compiled .class files (generated)
├── run.bat                       # Windows batch script (compile & run)
├── run.ps1                       # Windows PowerShell script (compile & run)
├── run.sh                        # Linux/Mac shell script (compile & run)
├── expenses.txt                  # Data file (auto-created on first run)
├── README.md                     # Project documentation
├── QUICK_START.txt              # Quick reference guide
├── .gitignore                    # Git ignore rules
└── LICENSE                       # MIT License

## Class Descriptions

### 1. Expense.java
- **Purpose**: Represents a single expense entry
- **Fields**: 
  - `double amount` - The expense amount
  - `String category` - Category of expense
  - `LocalDate date` - Date of expense
- **Methods**:
  - Constructor with all fields
  - Getters for all fields
  - `toString()` - Formatted string representation

### 2. ExpenseManager.java
- **Purpose**: Handles all expense management operations
- **Key Methods**:
  - `addExpense()` - Add new expense
  - `viewAllExpenses()` - Display all expenses
  - `getTotalExpense()` - Calculate total amount
  - `getCategoryWiseSummary()` - Returns HashMap with category totals
  - `searchExpensesByDate()` - Find expenses by date
  - `deleteExpense()` - Remove an expense
  - `saveExpensesToFile()` - Write expenses to file
  - `loadExpensesFromFile()` - Read expenses from file
- **Data Structure**: ArrayList<Expense> for in-memory storage
- **File Format**: Each expense stored as `date|category|amount` on separate lines

### 3. SmartExpenseTracker.java
- **Purpose**: Main entry point with menu-driven interface
- **Features**:
  - Main menu loop (runs until user selects Exit)
  - Input validation for all user inputs
  - Date parsing with `LocalDate` and `DateTimeFormatter`
  - Clear console output with formatted separators
  - Error handling for invalid inputs

## Menu Options

1. **Add Expense** - Record a new expense with amount, category, and date
2. **View All Expenses** - Display all recorded expenses as a numbered list
3. **View Total Expense** - Show total amount and count of expenses
4. **View Category-wise Summary** - Breakdown expenses by category
5. **Search Expenses by Date** - Find all expenses on a specific date
6. **Delete an Expense** - Remove an expense by number
7. **Exit** - Save and close the application

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK) 8** or later
- **Terminal** or **Command Prompt** with access to Java
- **Write permissions** in the application directory

### Installation

1. **Clone the repository** (or download the ZIP):
   ```bash
   git clone https://github.com/AkalyaG0829/Smart-Expense-Tracker
   cd Smart-Expense-Tracker
   ```

2. **Verify Java installation**:
   ```bash
   java -version
   javac -version
   ```

## 📖 How to Run

### On Windows (Option 1 - Easiest):
**Using PowerShell script** (recommended):
```powershell
Set-ExecutionPolicy -ExecutionPolicy Bypass -Scope Process
.\run.ps1
```

**Using batch script**:
```cmd
run.bat
```

### On Windows (Option 2 - Manual):
```bash
cd src
javac -d ../bin Expense.java ExpenseManager.java SmartExpenseTracker.java
cd ../bin
java SmartExpenseTracker
```

### On Linux/Mac (Option 1 - Easiest):
```bash
chmod +x run.sh
./run.sh
```

### On Linux/Mac (Option 2 - Manual):
```bash
cd src
javac -d ../bin Expense.java ExpenseManager.java SmartExpenseTracker.java
cd ../bin
java SmartExpenseTracker
```

## Date Format

- **Input format**: `yyyy-MM-dd` (e.g., `2026-02-15`)
- **Default**: Pressing Enter uses today's date when adding expenses
- **Example**: `2026-12-25` for December 25, 2026

## 💾 File Storage

- **Location**: Expenses are saved in `expenses.txt` in the application directory
- **Creation**: File is auto-created on first expense addition
- **Format**: Plain text with entries as `date|category|amount`
- **Persistence**: All data loads automatically on application startup
- **Auto-save**: Every add/delete operation updates the file immediately

### Example `expenses.txt`:
```
2026-02-15|Food|25.50
2026-02-14|Transport|10.00
2026-02-13|Entertainment|45.75
```

## 🔧 Data Types Used

- **ArrayList<Expense>** - In-memory expense storage
- **HashMap<String, Double>** - Category-wise totals calculation
- **LocalDate** - Date handling (Java 8+ java.time package)
- **Scanner** - User input handling
- **File I/O** - File reading and writing operations

## Notes

✓ All expenses persist in `expenses.txt` between sessions  
✓ The application validates all numeric inputs  
✓ Dates must be in `yyyy-MM-dd` format  
✓ Categories are case-sensitive  
✓ Delete operations immediately update the file  
✓ No external dependencies - uses only Java standard library  

## 📝 Example Usage

```
============================================================
            SMART EXPENSE TRACKER
============================================================
Welcome! Manage your expenses efficiently.
All data is automatically saved to 'expenses.txt'
============================================================

============================================================
MAIN MENU
============================================================
1. Add Expense
2. View All Expenses
3. View Total Expense
4. View Category-wise Summary
5. Search Expenses by Date
6. Delete an Expense
7. Exit
============================================================
Enter your choice: 1

============================================================
ADD NEW EXPENSE
============================================================
Enter amount ($): 50.00
Enter category (e.g., Food, Transport, Entertainment): Food
Enter date (yyyy-MM-dd) or press Enter for today: 
✓ Expense added successfully!
```

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork the repository**
2. **Create a feature branch** (`git checkout -b feature/amazing-feature`)
3. **Commit your changes** (`git commit -m 'Add amazing feature'`)
4. **Push to the branch** (`git push origin feature/amazing-feature`)
5. **Open a Pull Request**

### Areas for Improvement:
- GUI version using Swing/JavaFX
- SQLite database support instead of text files
- Export to CSV/PDF functionality
- Monthly/yearly expense reports
- Budget tracking features
- Receipt image attachment
- Multi-user support

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Author

Created as a comprehensive Java console application demonstrating:
- ✅ Object-Oriented Programming (OOP) principles
- ✅ File I/O operations in Java
- ✅ ArrayList and HashMap data structures
- ✅ LocalDate for date handling
- ✅ Menu-driven application design
- ✅ Input validation and error handling

---

**Made with ❤️ by Your Akalya.G**

If you found this project helpful, please give it a ⭐ on GitHub!
