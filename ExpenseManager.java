import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class ExpenseManager {

    private ArrayList<Expense> expenses = new ArrayList<>();
    private int nextId = 1;


// Add expense with duplicate ID validation
public void addExpense(double amount, String category,
                       String description, String date) {

    if (amount <= 0) {
        System.out.println("Error: Amount must be greater than zero!");
        return;
    }

    Expense expense = new Expense(
        nextId, amount, category, description, date
    );

    expenses.add(expense);

    System.out.println("Expense added successfully!");
    System.out.println("Generated Expense ID: " + nextId);

    nextId++;
}
    // 2. View expenses
public void viewExpenses() {

    if (expenses.isEmpty()) {
        System.out.println("No expenses found.");
        return;
    }

    System.out.println("\n==============================================================");
    System.out.printf("%-5s %-10s %-15s %-20s %-12s%n",
            "ID", "Amount", "Category", "Description", "Date");

    System.out.println("==============================================================");

    for (Expense expense : expenses) {

        System.out.printf("%-5d %-10.2f %-15s %-20s %-12s%n",
                expense.getId(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getDescription(),
                expense.getDate());
    }

    System.out.println("==============================================================");
}    // 3. Search expense
    public Expense searchExpense(int id) {

        for (Expense expense : expenses) {
            if (expense.getId() == id) {
                return expense;
            }
        }

        return null;
    }

    // 4. Update expense
    public boolean updateExpense(int id, double amount,
                                 String category, String description,
                                 String date) {

        Expense expense = searchExpense(id);

        if (expense != null) {
            expense.setAmount(amount);
            expense.setCategory(category);
            expense.setDescription(description);
            expense.setDate(date);

            System.out.println("Expense updated successfully!");
            return true;
        }

        System.out.println("Expense not found!");
        return false;
    }

    // 5. Delete expense
    public boolean deleteExpense(int id) {

        Expense expense = searchExpense(id);

        if (expense != null) {
            expenses.remove(expense);
            System.out.println("Expense deleted successfully!");
            return true;
        }

        System.out.println("Expense not found!");
        return false;
    }
    // Calculate total expenses
public double calculateTotal() {

    double total = 0;

    for (Expense expense : expenses) {
        total += expense.getAmount();
    }

    return total;
}
// Display category-wise summary
public void categorySummary() {

    if (expenses.isEmpty()) {
        System.out.println("No expenses found.");
        return;
    }

    ArrayList<String> categories = new ArrayList<>();

    for (Expense expense : expenses) {

        String category = expense.getCategory();

        if (!categories.contains(category)) {
            categories.add(category);
        }
    }

    for (String category : categories) {

        double categoryTotal = 0;

        for (Expense expense : expenses) {

            if (expense.getCategory().equalsIgnoreCase(category)) {
                categoryTotal += expense.getAmount();
            }
        }

        System.out.println(category + ": ₹" + categoryTotal);
    }
}
// Calculate monthly expenses
public double monthlySummary(String month) {

    double total = 0;

    for (Expense expense : expenses) {

        String date = expense.getDate();

        // Check whether the date belongs to the selected month
        if (date.startsWith(month)) {
            total += expense.getAmount();
        }
    }

    return total;
}
// Save expenses to file
public void saveExpenses() {

    try (FileWriter writer = new FileWriter("expenses.txt")) {

        if (expenses.isEmpty()) {
            System.out.println("No expenses available to save.");
            return;
        }

        for (Expense expense : expenses) {

            writer.write(
                expense.getId() + "," +
                expense.getAmount() + "," +
                expense.getCategory() + "," +
                expense.getDescription() + "," +
                expense.getDate() + "\n"
            );
        }

        System.out.println("Expenses saved successfully!");

    } catch (IOException e) {

        System.out.println("Error saving expenses: " + e.getMessage());
    }
}
private String escapeCSV(String value) {

    if (value == null) {
        return "";
    }

    value = value.replace("\"", "\"\"");

    return "\"" + value + "\"";
}
public void exportToCSV() {
    try (FileWriter writer = new FileWriter("expenses_export.csv")) {

        writer.write("ID,Amount,Category,Description,Date\n");

        for (Expense expense : expenses) {
            writer.write(
                expense.getId() + "," +
                expense.getAmount() + "," +
                escapeCSV(expense.getCategory()) + "," +
                escapeCSV(expense.getDescription()) + "," +
                expense.getDate() + "\n"
            );
        }

        System.out.println("Expenses exported to CSV successfully!");

    } catch (IOException e) {
        System.out.println("Error exporting expenses: " + e.getMessage());
    }
}
// Load expenses from file
public void loadExpenses() {

    File file = new File("expenses.txt");

    if (!file.exists()) {
        System.out.println("No previous expense records found.");
        return;
    }

    expenses.clear();

    try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",", 5);

            if (data.length == 5) {

                int id = Integer.parseInt(data[0]);
                double amount = Double.parseDouble(data[1]);

                Expense expense = new Expense(
                    id,
                    amount,
                    data[2],
                    data[3],
                    data[4]
                );

                expenses.add(expense);
                if (id >= nextId) {
    nextId = id + 1;
}
            }
        }

        System.out.println("Expenses loaded successfully!");

    } catch (IOException | NumberFormatException e) {

        System.out.println("Error loading expenses: " + e.getMessage());
    }
}
public void sortExpensesByAmount() {
    if (expenses.isEmpty()) {
        System.out.println("No expenses available to sort.");
        return;
    }

    expenses.sort(Comparator.comparingDouble(Expense::getAmount));

    System.out.println("\nExpenses sorted by amount (Low to High):");
    viewExpenses();
}
public void sortExpensesByDate() {

    if (expenses.isEmpty()) {
        System.out.println("No expenses available to sort.");
        return;
    }

    expenses.sort(
        Comparator.comparing(Expense::getDate)
    );

    System.out.println("\nExpenses sorted by date (Oldest to Newest):");

    viewExpenses();
}
public void displayDashboard() {

    if (expenses.isEmpty()) {
        System.out.println("No expenses available for dashboard.");
        return;
    }

    double total = 0;
    double highest = expenses.get(0).getAmount();
    double lowest = expenses.get(0).getAmount();

    ArrayList<String> categories = new ArrayList<>();

    for (Expense expense : expenses) {

        double amount = expense.getAmount();

        total += amount;

        if (amount > highest) {
            highest = amount;
        }

        if (amount < lowest) {
            lowest = amount;
        }

        String category = expense.getCategory();

        if (!categories.contains(category.toLowerCase())) {
            categories.add(category.toLowerCase());
        }
    }

    System.out.println("\n======================================");
    System.out.println("          EXPENSE DASHBOARD");
    System.out.println("======================================");

    System.out.println("Total Expenses     : " + expenses.size());
    System.out.printf("Total Amount Spent : Rs. %.2f%n", total);
System.out.printf("Highest Expense    : Rs. %.2f%n", highest);
System.out.printf("Lowest Expense     : Rs. %.2f%n", lowest);
    System.out.println("Total Categories   : " + categories.size());

    System.out.println("======================================");
}
} // End of ExpenseManager class