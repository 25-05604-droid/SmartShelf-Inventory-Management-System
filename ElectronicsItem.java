public class ElectronicsItem extends Item {
    private int warrantyMonths;

    public ElectronicsItem(
        String id,
        String name,
        int quantity,
        double price,
        int warrantyMonths
    ) {
        super(id, name, quantity, price);
        setWarrantyMonths(warrantyMonths);
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) {
            throw new IllegalArgumentException(
                "Warranty months cannot be negative."
            );
        }
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getDetails() {
        return "[ELECTRONICS] " + getId()
            + " | " + getName()
            + " | Qty: " + getQuantity()
            + " | Unit price: " + money(getPrice())
            + " | Warranty: " + warrantyMonths + " month(s)"
            + " | Stock value: " + money(calculateValue());
    }
}
