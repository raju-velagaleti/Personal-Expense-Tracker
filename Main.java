
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        // Load previous records
        manager.loadExpenses();

        int choice;

        while (true) {

            System.out.println("\n==========================================");
System.out.println("       PERSONAL EXPENSE TRACKER");
System.out.println("==========================================");
System.out.println("  1. Add New Expense");
System.out.println("  2. View All Expenses");
System.out.println("  3. Search Expense");
System.out.println("  4. Update Expense");
System.out.println("  5. Delete Expense");
System.out.println("  6. Total Expenses");
System.out.println("  7. Category-wise Summary");
System.out.println("  8. Monthly Summary");
System.out.println("  9. Save Expenses");
System.out.println(" 10. Export Expenses to CSV");
System.out.println(" 11. Sort Expenses by Amount");
System.out.println("12. Sort Expenses by Date");
System.out.println("13. View Expense Dashboard");

System.out.println("  0. Exit");
System.out.println("==========================================");

System.out.print("Enter your choice: ");

try {
    choice = Integer.parseInt(sc.nextLine());

    if (choice < 0 || choice > 13) {
        System.out.println("Invalid choice! Please enter a number from 0 to 13.");
        continue;
    }

} catch (NumberFormatException e) {
    System.out.println("Invalid input! Please enter a number.");
    continue;
}            

switch (choice) {

case 1:
    // Add Expense
    double amount;

    while (true) {
        System.out.print("Enter Amount: ");

        try {
            amount = Double.parseDouble(sc.nextLine());

            if (!Double.isFinite(amount) || amount <= 0) {
                System.out.println("Amount must be a valid number greater than zero!");
                continue;
            }
            break;

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount! Enter a valid number.");
        }
    }

    String category;

    while (true) {
        System.out.print("Enter Category: ");
        category = sc.nextLine().trim();

        if (category.isEmpty()) {
            System.out.println("Category cannot be empty!");
        } else {
            break;
        }
    }

    String description;

    while (true) {
        System.out.print("Enter Description: ");
        description = sc.nextLine().trim();

        if (description.isEmpty()) {
            System.out.println("Description cannot be empty!");
        } else {
            break;
        }
    }

    String date;

    while (true) {
        System.out.print("Enter Date (YYYY-MM-DD): ");
        date = sc.nextLine();

        try {
            java.time.LocalDate.parse(date);
            break;
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Invalid date! Use YYYY-MM-DD.");
        }
    }

    manager.addExpense(amount, category, description, date);
    manager.saveExpenses();
    break;
    case 2:
        // View All Expenses
        manager.viewExpenses();
        break;

    case 3:
        // Search Expense
        System.out.print("Enter Expense ID: ");
        int searchId;

        try {
            searchId = Integer.parseInt(sc.nextLine());

            if (searchId <= 0) {
                System.out.println("Expense ID must be positive.");
                break;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Enter a valid expense ID.");
            break;
        }

        Expense result = manager.searchExpense(searchId);

        if (result != null) {
            System.out.println("\nExpense found!");

            System.out.println("==============================================================");
            System.out.printf("%-5s %-10s %-15s %-20s %-12s%n",
                    "ID", "Amount", "Category", "Description", "Date");
            System.out.println("==============================================================");

            System.out.printf("%-5d %-10.2f %-15s %-20s %-12s%n",
                    result.getId(), result.getAmount(),
                    result.getCategory(), result.getDescription(),
                    result.getDate());

            System.out.println("==============================================================");
        } else {
            System.out.println("Expense not found!");
        }
        break;

case 4:
    // Update Expense
    System.out.print("Enter Expense ID: ");
    int updateId;

    try {
        updateId = Integer.parseInt(sc.nextLine());

        if (updateId <= 0) {
            System.out.println("Expense ID must be positive.");
            break;
        }
    } catch (NumberFormatException e) {
        System.out.println("Invalid input! Enter a valid expense ID.");
        break;
    }

    if (manager.searchExpense(updateId) == null) {
        System.out.println("Expense not found!");
        break;
    }

    double newAmount;

    while (true) {
        System.out.print("Enter New Amount: ");

        try {
            newAmount = Double.parseDouble(sc.nextLine());

            if (!Double.isFinite(newAmount) || newAmount <= 0) {
                System.out.println("Amount must be a valid number greater than zero!");
                continue;
            }
            break;

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount! Enter a valid number.");
        }
    }

    String newCategory;

    while (true) {
        System.out.print("Enter New Category: ");
        newCategory = sc.nextLine().trim();

        if (newCategory.isEmpty()) {
            System.out.println("Category cannot be empty!");
        } else {
            break;
        }
    }

    String newDescription;

    while (true) {
        System.out.print("Enter New Description: ");
        newDescription = sc.nextLine().trim();

        if (newDescription.isEmpty()) {
            System.out.println("Description cannot be empty!");
        } else {
            break;
        }
    }

    String newDate;

    while (true) {
        System.out.print("Enter New Date (YYYY-MM-DD): ");
        newDate = sc.nextLine();

        try {
            java.time.LocalDate.parse(newDate);
            break;
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Invalid date! Use YYYY-MM-DD.");
        }
    }

    if (manager.updateExpense(
            updateId, newAmount, newCategory,
            newDescription, newDate)) {

        manager.saveExpenses();

        Expense updatedExpense = manager.searchExpense(updateId);

        if (updatedExpense != null) {
            System.out.println("\nUpdated Expense Details:");

            System.out.println("==============================================================");
            System.out.printf("%-5s %-10s %-15s %-20s %-12s%n",
                    "ID", "Amount", "Category", "Description", "Date");
            System.out.println("==============================================================");

            System.out.printf("%-5d %-10.2f %-15s %-20s %-12s%n",
                    updatedExpense.getId(),
                    updatedExpense.getAmount(),
                    updatedExpense.getCategory(),
                    updatedExpense.getDescription(),
                    updatedExpense.getDate());

            System.out.println("==============================================================");
        }
    }
    break;
case 5:
    // Delete Expense
    System.out.print("Enter Expense ID: ");
    int deleteId;

    try {
        String input = sc.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Expense ID cannot be empty.");
            break;
        }

        deleteId = Integer.parseInt(input);

        if (deleteId <= 0) {
            System.out.println("Expense ID must be positive.");
            break;
        }

    } catch (NumberFormatException e) {
        System.out.println("Invalid input! Enter a valid expense ID.");
        break;
    }

    Expense expenseToDelete = manager.searchExpense(deleteId);

    if (expenseToDelete == null) {
        System.out.println("Expense not found!");
        break;
    }

    System.out.println("\nExpense to be deleted:");

    System.out.println("==============================================================");
    System.out.printf("%-5s %-10s %-15s %-20s %-12s%n",
            "ID", "Amount", "Category", "Description", "Date");
    System.out.println("==============================================================");

    System.out.printf("%-5d %-10.2f %-15s %-20s %-12s%n",
            expenseToDelete.getId(),
            expenseToDelete.getAmount(),
            expenseToDelete.getCategory(),
            expenseToDelete.getDescription(),
            expenseToDelete.getDate());

    System.out.println("==============================================================");

    System.out.print("Are you sure you want to delete this expense? (yes/no): ");
    String confirmation = sc.nextLine().trim();

    if (confirmation.equalsIgnoreCase("yes")) {

        if (manager.deleteExpense(deleteId)) {
            manager.saveExpenses();
            System.out.println("Expense deleted successfully!");
        }

    } else if (confirmation.equalsIgnoreCase("no")) {
        System.out.println("Deletion cancelled.");
    } else {
        System.out.println("Invalid confirmation! Deletion cancelled.");
    }

    break;

    case 6:
        // Total Expenses
        System.out.printf("Total Expenses: Rs. %.2f%n",
                manager.calculateTotal());
        break;

    case 7:
        // Category Summary
        System.out.println("\n--- Category Summary ---");
        manager.categorySummary();
        break;

case 8:
    // Monthly Summary
    System.out.print("Enter Month (YYYY-MM): ");
    String month = sc.nextLine().trim();

    if (month.isEmpty()) {
        System.out.println("Month cannot be empty.");
        break;
    }

    try {
        java.time.YearMonth.parse(month);

        double monthlyTotal = manager.monthlySummary(month);

        System.out.printf("Monthly Total: Rs. %.2f%n", monthlyTotal);

    } catch (java.time.format.DateTimeParseException e) {
        System.out.println("Invalid month! Use YYYY-MM (e.g., 2026-12).");
    }
    break;

    case 9:
        // Save Expenses
        manager.saveExpenses();
        break;
        case 10:
    // Export Expenses to CSV
    manager.exportToCSV();
    break;
    case 11:
    manager.sortExpensesByAmount();
    break;

case 12:
    manager.sortExpensesByDate();
    break;
    case 13:
    manager.displayDashboard();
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
