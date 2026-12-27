import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> members = new ArrayList<String>();
        System.out.println("==================================");
        System.out.println("       MESS BILL SPLITTER");
        System.out.println("==================================");
        System.out.print("Enter number of members: ");
        int count = sc.nextInt();
        sc.nextLine();
        if (count <= 0) {
            System.out.println("At least one member is required.");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.print("Enter member " + (i + 1) + " name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty() || members.contains(name)) {
                System.out.println("Invalid or duplicate name. Try again.");
                i--;
                continue;
            }
            members.add(name);
        }
        MessBillSplitter splitter = new MessBillSplitter(members);
        int choice;
        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expense History");
            System.out.println("3. View Member Balances");
            System.out.println("4. Settle Up");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Who paid? ");
                    String paidBy = sc.nextLine().trim();
                    System.out.print("Enter amount: ₹");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter expense description: ");
                    String description = sc.nextLine().trim();
                    splitter.addExpense(paidBy, amount, description);
                    break;
                case 2:
                    splitter.showExpenses();
                    break;
                case 3:
                    splitter.showBalances();
                    break;
                case 4:
                    splitter.settleUp();
                    break;
                case 5:
                    System.out.println("Thank you for using Mess Bill Splitter!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);
        sc.close();
    }
}
