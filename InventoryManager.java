import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class InventoryManager {
    private final ArrayList<Item> inventoryList = new ArrayList<>();

    public void addItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        if (findItem(item.getId()) != null) {
            throw new IllegalArgumentException(
                "An item with that ID already exists."
            );
        }

        inventoryList.add(item);
    }

    public Item findItem(String id) {
        for (Item item : inventoryList) {
            if (item.getId().equalsIgnoreCase(id.trim())) {
                return item;
            }
        }
        return null;
    }

    public boolean updateStock(String id, int newQuantity) {
        Item item = findItem(id);

        if (item == null) {
            return false;
        }

        item.setQuantity(newQuantity);
        return true;
    }

    public void displayInventory() {
        if (inventoryList.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("\n------------- INVENTORY -------------");

        for (Item item : inventoryList) {
            System.out.println(item.getDetails());
        }

        System.out.println("--------------------------------------");

        System.out.println(
            "TOTAL ASSET VALUE: "
            + formatMoney(calculateTotalAssetValue())
        );
    }

    public double calculateTotalAssetValue() {
        double total = 0;

        for (Item item : inventoryList) {
            total += item.calculateValue();
        }

        return total;
    }

    public int getItemCount() {
        return inventoryList.size();
    }

    private String formatMoney(double amount) {
        return NumberFormat.getCurrencyInstance(
            new Locale("en", "PH")
        ).format(amount);
    }
}
