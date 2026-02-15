import java.time.LocalDate;
import java.io.Serializable;
public class Expense implements Serializable {
    private static final long serialVersionUID = 1L;
    private double amount;
    private String category;
    private LocalDate date;
    
    public Expense(double amount, String category, LocalDate date) {
        this.amount = amount;
        this.category = category;
        this.date = date;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getCategory() {
        return category;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    @Override
    public String toString() {
        return String.format("Date: %s | Category: %-15s | Amount: $%.2f", 
                           date, category, amount);
    }
}
