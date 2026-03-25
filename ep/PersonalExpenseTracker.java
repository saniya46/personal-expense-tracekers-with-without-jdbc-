import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String date;
    String category;
    double amount;

    Expense(String date, String category, double amount) {
        this.date = date;
        this.category = category;
        this.amount = amount;
    }

    void display() {
        System.out.printf("%s | %s | ₹%.2f%n", date, category, amount);
    }
}

public class PersonalExpenseTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- Personal Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next(); // discard invalid input
            }

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Date (dd/mm/yyyy): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Enter a valid amount!");
                        sc.next();
                    }
                    double amount = sc.nextDouble();
                    sc.nextLine(); // clear buffer

                    expenses.add(new Expense(date, category, amount));
                    System.out.println("Expense Added Successfully!");
                    break;

                case 2:
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded.");
                    } else {
                        System.out.println("\nDate | Category | Amount");
                        System.out.println("-------------------------------");
                        for (Expense e : expenses) {
                            e.display();
                        }
                    }
                    break;

                case 3:
                    double total = 0;
                    for (Expense e : expenses) {
                        total += e.amount;
                    }
                    System.out.printf("Total Expense: ₹%.2f%n", total);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
