public class Expense {
    private String paidBy;
    private double amount;
    private String description;
    public Expense(String paidBy, double amount, String description) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.description = description;
    }
    public String getPaidBy() {
        return paidBy;
    }
    public double getAmount() {
        return amount;
    }
    public String getDescription() {
        return description;
    }
    public void displayExpense() {
        System.out.printf("%-15s ₹%-12.2f %s%n",
                paidBy, amount, description);
    }
}
