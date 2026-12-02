
public class Expense {

    private int id;
    private double amount;
    private String category;
    private String description;
    private String date;

    // Constructor
    public Expense(int id, double amount, String category,
                   String description, String date) {

        this.id = id;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }
    // Setter methods
public void setAmount(double amount) {
    this.amount = amount;
}

public void setCategory(String category) {
    this.category = category;
}

public void setDescription(String description) {
    this.description = description;
}

public void setDate(String date) {
    this.date = date;
}
}
