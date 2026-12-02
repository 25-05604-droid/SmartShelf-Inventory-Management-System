import java.text.NumberFormat;
import java.util.Locale;

public abstract class Item {
    private final String id;
    private String name;
    private int quantity;
    private double price;

    public Item(String id, String name, int quantity, double price) {
        this.id = requireText(id, "Item ID");
        setName(name);
        setQuantity(quantity);
        setPrice(price);
    }

    private String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    // Setters
    public void setName(String name) {
        this.name = requireText(name, "Item name");
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Quantity cannot be negative."
            );
        }
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException(
                "Price cannot be negative."
            );
        }
        this.price = price;
    }

    public double calculateValue() {
        return quantity * price;
    }

    protected String money(double amount) {
        return NumberFormat.getCurrencyInstance(
            new Locale("en", "PH")
        ).format(amount);
    }

    public abstract String getDetails();
}
