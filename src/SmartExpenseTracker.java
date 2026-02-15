import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

/**
 * SmartExpenseTracker - Main class that provides a menu-driven console interface
 * for managing personal expenses. This is the entry point of the application.
 * 
 * Features:
 * - Add new expenses with category and date
 * - View all recorded expenses
 * - Calculate total expenses
 * - View category-wise breakdown
 * - Search expenses by date
 * - Delete expenses
 * - Persistent file storage
 */
public class SmartExpenseTracker {
    
    private static Scanner scanner;
    private static ExpenseManager manager;
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        manager = new ExpenseManager();
        
      
        displayWelcomeMessage();
        
       
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ", 1, 7);
            
           
            switch (choice) {
                case 1:
                    addExpenseMenu();
                    break;
                case 2:
                    manager.viewAllExpenses();
                    break;
                case 3:
                    viewTotalExpense();
                    break;
                case 4:
                    manager.displayCategoryWiseSummary();
                    break;
                case 5:
                    searchExpensesByDateMenu();
                    break;
                case 6:
                    deleteExpenseMenu();
                    break;
                case 7:
                    running = false;
                    displayExitMessage();
                    break;
            }
            
            
            if (running) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
                clearScreen();
            }
        }
        
        
        scanner.close();
    }
    
   
    private static void displayWelcomeMessage() {
        clearScreen();
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" ".repeat(12) + "SMART EXPENSE TRACKER");
        System.out.println("=".repeat(60));
        System.out.println("Welcome! Manage your expenses efficiently.");
        System.out.println("All data is automatically saved to 'expenses.txt'");
        System.out.println("=".repeat(60) + "\n");
    }
    
   
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Total Expense");
        System.out.println("4. View Category-wise Summary");
        System.out.println("5. Search Expenses by Date");
        System.out.println("6. Delete an Expense");
        System.out.println("7. Exit");
        System.out.println("=".repeat(60));
    }
    
    
    private static void addExpenseMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ADD NEW EXPENSE");
        System.out.println("=".repeat(60));
        
        try {
            
            double amount = getDoubleInput("Enter amount ($): ");
            
            if (amount <= 0) {
                System.out.println("✗ Amount must be greater than 0!");
                return;
            }
            
           
            System.out.print("Enter category (e.g., Food, Transport, Entertainment): ");
            String category = scanner.nextLine().trim();
            
            if (category.isEmpty()) {
                System.out.println("✗ Category cannot be empty!");
                return;
            }
            System.out.print("Enter date (yyyy-MM-dd) or press Enter for today: ");
            String dateInput = scanner.nextLine().trim();
            
            LocalDate date;
            if (dateInput.isEmpty()) {
                date = LocalDate.now();
            } else {
                try {
                    date = LocalDate.parse(dateInput, dateFormatter);
                } catch (DateTimeParseException e) {
                    System.out.println("✗ Invalid date format! Please use yyyy-MM-dd");
                    return;
                }
            }
            
            Expense expense = new Expense(amount, category, date);
            manager.addExpense(expense);
            
        } catch (Exception e) {
            System.out.println("✗ Error adding expense: " + e.getMessage());
        }
    }
    

    private static void viewTotalExpense() {
        double total = manager.getTotalExpense();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("TOTAL EXPENSE");
        System.out.println("=".repeat(60));
        
        if (manager.getExpenseCount() == 0) {
            System.out.println("No expenses recorded yet!");
        } else {
            System.out.printf("Total Expense: $%.2f%n", total);
            System.out.printf("Number of Expenses: %d%n", manager.getExpenseCount());
        }
        
        System.out.println("=".repeat(60));
    }
    
    private static void searchExpensesByDateMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SEARCH EXPENSES BY DATE");
        System.out.println("=".repeat(60));
        System.out.print("Enter date (yyyy-MM-dd): ");
        
        try {
            String dateInput = scanner.nextLine().trim();
            LocalDate date = LocalDate.parse(dateInput, dateFormatter);
            manager.searchExpensesByDate(date);
            
        } catch (DateTimeParseException e) {
            System.out.println("✗ Invalid date format! Please use yyyy-MM-dd");
        }
    }
    
    private static void deleteExpenseMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DELETE EXPENSE");
        System.out.println("=".repeat(60));
        
        if (manager.getExpenseCount() == 0) {
            System.out.println("No expenses to delete!");
            return;
        }
        
        manager.viewAllExpenses();
        
        int expenseNumber = getIntInput("Enter the expense number to delete (or 0 to cancel): ",
                                       0, manager.getExpenseCount());
        
        if (expenseNumber > 0) {
            manager.deleteExpense(expenseNumber);
        } else {
            System.out.println("✗ Deletion cancelled!");
        }
    }

    private static void displayExitMessage() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Thank you for using Smart Expense Tracker!");
        System.out.println("Your expenses have been saved to 'expenses.txt'");
        System.out.println("=".repeat(60) + "\n");
    }
    
    private static int getIntInput(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int input = Integer.parseInt(scanner.nextLine().trim());
                
                if (input < min || input > max) {
                    System.out.printf("✗ Please enter a number between %d and %d%n", min, max);
                    continue;
                }
                
                return input;
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double input = Double.parseDouble(scanner.nextLine().trim());
                return input;
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
            }
        }
    }
    
    private static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
           
            for (int i = 0; i < 20; i++) {
                System.out.println();
            }
        }
    }
}
