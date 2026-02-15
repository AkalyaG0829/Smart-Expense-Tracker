#!/bin/bash
# Smart Expense Tracker - Compile and Run Script for Linux/Mac

echo ""
echo "===================================="
echo "Smart Expense Tracker"
echo "===================================="
echo ""

# Navigate to src directory
cd src

# Compile all Java files
echo "Compiling Java files..."
javac -d ../bin Expense.java ExpenseManager.java SmartExpenseTracker.java

# Check if compilation was successful
if [ $? -ne 0 ]; then
    echo ""
    echo "Error: Compilation failed!"
    echo "Make sure you have Java Development Kit (JDK) installed."
    exit 1
fi

echo "Compilation successful!"
echo ""

# Navigate back to main directory
cd ..

# Run the application
echo "Running Smart Expense Tracker..."
echo ""
cd bin
java SmartExpenseTracker
cd ..
