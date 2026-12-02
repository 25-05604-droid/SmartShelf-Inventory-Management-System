import java.time.LocalDate;

public class PerishableItem extends Item {
    private LocalDate expirationDate;

    public PerishableItem(
        String id,
        String name,
        int quantity,
        double price,
        LocalDate expirationDate
    ) {
        super(id, name, quantity, price);
        setExpirationDate(expirationDate);
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        if (expirationDate == null) {
            throw new IllegalArgumentException(
                "Expiration date is required."
            );
        }
        this.expirationDate = expirationDate;
    }

    public boolean isExpired() {
        return expirationDate.isBefore(LocalDate.now());
    }

    @Override
    public String getDetails() {
        return "[PERISHABLE] " + getId()
            + " | " + getName()
            + " | Qty: " + getQuantity()
            + " | Unit price: " + money(getPrice())
            + " | Expiration: " + expirationDate
            + " | Status: " + (isExpired() ? "EXPIRED" : "Not expired")
            + " | Stock value: " + money(calculateValue());
    }
}
