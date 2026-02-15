@echo off
REM Smart Expense Tracker - Compile and Run Script for Windows

echo.
echo ====================================
echo Smart Expense Tracker
echo ====================================
echo.

REM Navigate to src directory
cd src

REM Compile all Java files
echo Compiling Java files...
javac -d ..\bin Expense.java ExpenseManager.java SmartExpenseTracker.java

REM Check if compilation was successful
if %errorlevel% neq 0 (
    echo.
    echo Error: Compilation failed!
    echo Make sure you have Java Development Kit (JDK) installed.
    pause
    exit /b 1
)

echo Compilation successful!
echo.

REM Navigate back to main directory
cd ..

REM Run the application
echo Running Smart Expense Tracker...
echo.
cd bin
java SmartExpenseTracker
cd ..

pause
