# Smart Expense Tracker - PowerShell Script for Windows

Write-Host "`n====================================" -ForegroundColor Cyan
Write-Host "Smart Expense Tracker" -ForegroundColor Cyan
Write-Host "====================================" -ForegroundColor Cyan
Write-Host ""

# Get the script's directory
$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path

# Change to src directory
Write-Host "Compiling Java files..." -ForegroundColor Yellow
Set-Location -Path "$scriptPath\src"

# Compile all Java files
javac -d "..\bin" Expense.java ExpenseManager.java SmartExpenseTracker.java

# Check if compilation was successful
if ($LASTEXITCODE -ne 0) {
    Write-Host "`nError: Compilation failed!" -ForegroundColor Red
    Write-Host "Make sure you have Java Development Kit (JDK) installed." -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host ""

# Navigate to bin directory and run the application
Write-Host "Running Smart Expense Tracker..." -ForegroundColor Yellow
Write-Host ""
Set-Location -Path "$scriptPath\bin"
java SmartExpenseTracker

# Return to original directory
Set-Location -Path $scriptPath
