import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MessBillSplitter {
    private ArrayList<Expense> expenses;
    private HashMap<String, Double> balances;
    public MessBillSplitter(ArrayList<String> members) {
        expenses = new ArrayList<Expense>();
        balances = new HashMap<String, Double>();
        for (int i = 0; i < members.size(); i++) {
            balances.put(members.get(i), 0.0);
        }
    }

    public void addExpense(String paidBy, double amount, String description) {
        if (!balances.containsKey(paidBy)) {
            System.out.println("Member not found!");
            return;
        }
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero!");
            return;
        }
        Expense expense = new Expense(paidBy, amount, description);
        expenses.add(expense);
        double share = Math.round((amount / balances.size()) * 100.0) / 100.0;
        for (String member : balances.keySet()) {
            double currentBalance = balances.get(member);
            if (member.equals(paidBy)) {
                balances.put(member, currentBalance + amount - share);
            } else {
                balances.put(member, currentBalance - share);
            }
        }
        System.out.println("Expense added successfully!");
    }

    public void showExpenses() {
        System.out.println("\n========== EXPENSE HISTORY ==========");
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        System.out.printf("%-15s %-13s %s%n",
                "Paid By", "Amount", "Description");
        for (int i = 0; i < expenses.size(); i++) {
            expenses.get(i).displayExpense();
        }
    }

    public void showBalances() {
        System.out.println("\n========== MEMBER BALANCES ==========");
        for (Map.Entry<String, Double> entry : balances.entrySet()) {
            double balance = entry.getValue();
            System.out.printf("%-15s ", entry.getKey());
            if (balance > 0.009) {
                System.out.printf("Gets back: ₹%.2f%n", balance);
            } else if (balance < -0.009) {
                System.out.printf("Owes: ₹%.2f%n", -balance);
            } else {
                System.out.println("Settled");
            }
        }
    }

    public void settleUp() {
        ArrayList<String> creditors = new ArrayList<String>();
        ArrayList<String> debtors = new ArrayList<String>();
        HashMap<String, Double> remaining = new HashMap<String, Double>();
        for (String member : balances.keySet()) {
            double balance = Math.round(balances.get(member) * 100.0) / 100.0;
            if (balance > 0.009) {
                creditors.add(member);
                remaining.put(member, balance);
            } else if (balance < -0.009) {
                debtors.add(member);
                remaining.put(member, -balance);
            }
        }
        System.out.println("\n========== SETTLEMENT SUMMARY ==========");
        if (creditors.isEmpty() && debtors.isEmpty()) {
            System.out.println("Everyone is settled!");
            return;
        }
        int i = 0;
        int j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            String debtor = debtors.get(i);
            String creditor = creditors.get(j);
            double debt = remaining.get(debtor);
            double credit = remaining.get(creditor);
            double payment = Math.min(debt, credit);
            payment = Math.round(payment * 100.0) / 100.0;
            System.out.printf("%s pays %s: ₹%.2f%n",
                    debtor, creditor, payment);
            remaining.put(debtor,
                    Math.round((debt - payment) * 100.0) / 100.0);
            remaining.put(creditor,
                    Math.round((credit - payment) * 100.0) / 100.0);
            if (remaining.get(debtor) < 0.009) {
                i++;
            }
            if (remaining.get(creditor) < 0.009) {
                j++;
            }
        }
    }
}
