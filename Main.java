
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        // Load previous records
        manager.loadExpenses();

        int choice;

        while (true) {

            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Update Expense");
            System.out.println("5. Delete Expense");
            System.out.println("6. Total Expenses");
            System.out.println("7. Category-wise Summary");
            System.out.println("8. Monthly Summary");
            System.out.println("9. Save Expenses");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
try {
    choice = Integer.parseInt(sc.nextLine());

} catch (NumberFormatException e) {
    System.out.println("Please enter a number from 0 to 9!");
    continue;
}
            switch (choice) {

                case 1:
                    // Add Expense
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    double amount;

while (true) {

    System.out.print("Enter Amount: ");

    try {
        amount = Double.parseDouble(sc.nextLine());

        if (amount > 0) {
            break;
        }

        System.out.println("Amount must be greater than zero!");

    } catch (NumberFormatException e) {
        System.out.println("Please enter a valid amount!");
    }
}

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    String date;

while (true) {

    System.out.print("Enter Date (YYYY-MM-DD): ");

    date = sc.nextLine();

    try {
        LocalDate.parse(date);
        break;

    } catch (DateTimeParseException e) {
        System.out.println("Invalid date! Use YYYY-MM-DD format.");
    }
}
                    Expense expense = new Expense(
                        id, amount, category, description, date
                    );

                    manager.addExpense(expense);
                    manager.saveExpenses();
                    break;

                case 2:
                    // View Expenses
                    manager.viewExpenses();
                    break;

                case 3:
                    // Search Expense
                    System.out.print("Enter Expense ID: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    Expense result = manager.searchExpense(searchId);

                    if (result != null) {
                        System.out.println("Expense found!");
                        System.out.println("ID: " + result.getId());
                        System.out.println("Amount: " + result.getAmount());
                        System.out.println("Category: " + result.getCategory());
                        System.out.println("Description: " + result.getDescription());
                        System.out.println("Date: " + result.getDate());
                    } else {
                        System.out.println("Expense not found!");
                    }
                    break;

                case 4:
                    // Update Expense
                    System.out.print("Enter Expense ID: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Amount: ");
                    double newAmount = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter New Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("Enter New Description: ");
                    String newDescription = sc.nextLine();

                    System.out.print("Enter New Date (YYYY-MM-DD): ");
                    String newDate = sc.nextLine();

                    if (manager.updateExpense(
                        updateId, newAmount, newCategory,
                        newDescription, newDate
                    )) {
                        manager.saveExpenses();
                    }
                    break;

                case 5:
                    // Delete Expense
                    System.out.print("Enter Expense ID: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    if (manager.deleteExpense(deleteId)) {
                        manager.saveExpenses();
                    }
                    break;

                case 6:
                    // Total Expenses
                    System.out.println(
                        "Total Expenses: Rs. " + manager.calculateTotal()
                    );
                    break;

                case 7:
                    // Category Summary
                    System.out.println("\n--- Category Summary ---");
                    manager.categorySummary();
                    break;

                case 8:
                    // Monthly Summary
                    System.out.print("Enter Month (YYYY-MM): ");
                    String month = sc.nextLine();

                    double monthlyTotal = manager.monthlySummary(month);

                    System.out.println(
                        "Monthly Total: Rs. " + monthlyTotal
                    );
                    break;

                case 9:
                    // Save Expenses
                    manager.saveExpenses();
                    break;

                case 0:
                    // Exit
                    manager.saveExpenses();
                    System.out.println("Thank you for using Personal Expense Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
