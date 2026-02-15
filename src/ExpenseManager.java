import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class ExpenseManager {
    private ArrayList<Expense> expenses;
    private static final String FILE_PATH = "expenses.txt";
    
    public ExpenseManager() {
        expenses = new ArrayList<>();
        loadExpensesFromFile();
    }
    
    public void addExpense(Expense expense) {
        if (expense != null) {
            expenses.add(expense);
            saveExpensesToFile();
            System.out.println("✓ Expense added successfully!");
        } else {
            System.out.println("✗ Invalid expense object!");
        }
    }
    
    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("No expenses found!");
            System.out.println("=".repeat(60));
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ALL EXPENSES");
        System.out.println("=".repeat(60));
       
        for (int i = 0; i < expenses.size(); i++) {
            System.out.printf("[%d] %s%n", i + 1, expenses.get(i));
        }
        
        System.out.println("=".repeat(60));
    }
    
    public double getTotalExpense() {
        double total = 0;
        for (Expense expense : expenses) {
            total += expense.getAmount();
        }
        return total;
    }
    
    public HashMap<String, Double> getCategoryWiseSummary() {
        HashMap<String, Double> categoryMap = new HashMap<>();
        
        for (Expense expense : expenses) {
            String category = expense.getCategory();
            double amount = expense.getAmount();
            
            // If category exists, add to it; otherwise create new entry
            categoryMap.put(category, categoryMap.getOrDefault(category, 0.0) + amount);
        }
        
        return categoryMap;
    }
    
    public void displayCategoryWiseSummary() {
        HashMap<String, Double> summary = getCategoryWiseSummary();
        
        if (summary.isEmpty()) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("No expenses found to summarize!");
            System.out.println("=".repeat(60));
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("CATEGORY-WISE SUMMARY");
        System.out.println("=".repeat(60));
        
        double grandTotal = 0;
        for (Map.Entry<String, Double> entry : summary.entrySet()) {
            System.out.printf("%-20s : $%.2f%n", entry.getKey(), entry.getValue());
            grandTotal += entry.getValue();
        }
        
        System.out.println("-".repeat(60));
        System.out.printf("%-20s : $%.2f%n", "TOTAL", grandTotal);
        System.out.println("=".repeat(60));
    }
    
    public void searchExpensesByDate(LocalDate date) {
        ArrayList<Expense> foundExpenses = new ArrayList<>();
        
        for (Expense expense : expenses) {
            if (expense.getDate().equals(date)) {
                foundExpenses.add(expense);
            }
        }
        
        if (foundExpenses.isEmpty()) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("No expenses found for date: " + date);
            System.out.println("=".repeat(60));
            return;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("EXPENSES FOR DATE: " + date);
        System.out.println("=".repeat(60));
        
        double dayTotal = 0;
        for (int i = 0; i < foundExpenses.size(); i++) {
            System.out.printf("[%d] %s%n", i + 1, foundExpenses.get(i));
            dayTotal += foundExpenses.get(i).getAmount();
        }
        
        System.out.println("-".repeat(60));
        System.out.printf("Total for %s: $%.2f%n", date, dayTotal);
        System.out.println("=".repeat(60));
    }
    

    public void deleteExpense(int index) {
       
        int actualIndex = index - 1;
        
        
        if (actualIndex < 0 || actualIndex >= expenses.size()) {
            System.out.println("✗ Invalid expense number!");
            return;
        }
        
        
        Expense removed = expenses.remove(actualIndex);
        saveExpensesToFile();
        System.out.println("✓ Expense deleted successfully!");
        System.out.println("  Removed: " + removed);
    }
    
    
    public void saveExpensesToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            // Write header
            writer.println("===============================================");
            writer.println("EXPENSE TRACKER - SAVED DATA");
            writer.println("===============================================");
            writer.println();
            
            
            for (Expense expense : expenses) {
                writer.println(expense.getDate() + "|" + 
                             expense.getCategory() + "|" + 
                             expense.getAmount());
            }
            
        } catch (IOException e) {
            System.out.println("✗ Error saving expenses to file: " + e.getMessage());
        }
    }
    
   
    public void loadExpensesFromFile() {
        File file = new File(FILE_PATH);
        
        
        if (!file.exists()) {
            System.out.println("► No existing expense data found. Starting fresh!");
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            int lineCount = 0;
            
            while ((line = reader.readLine()) != null) {
                if (line.isEmpty() || line.contains("=") || line.contains("-")) {
                    continue;
                }
                
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    try {
                        LocalDate date = LocalDate.parse(parts[0]);
                        String category = parts[1];
                        double amount = Double.parseDouble(parts[2]);
                        
                        expenses.add(new Expense(amount, category, date));
                        lineCount++;
                    } catch (NumberFormatException | DateTimeParseException e) {
                        System.out.println("⚠ Warning: Skipped invalid line: " + line);
                    }
                }
            }
            
            if (lineCount > 0) {
                System.out.println("► Loaded " + lineCount + " expense(s) from file!");
            }
            
        } catch (IOException e) {
            System.out.println("✗ Error loading expenses from file: " + e.getMessage());
        }
    }
    
   
    public int getExpenseCount() {
        return expenses.size();
    }
}
