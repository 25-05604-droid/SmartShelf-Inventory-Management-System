import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final InventoryManager manager =
        new InventoryManager();

    public static void main(String[] args) {

        boolean running = true;

        System.out.println("========================================");
        System.out.println("   SMARTSHELF INVENTORY MANAGEMENT");
        System.out.println("========================================");

        while (running) {

            showMenu();

            int choice = readInt("Choose an option: ", 1, 4);

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    manager.displayInventory();
                    break;

                case 3:
                    updateStock();
                    break;

                case 4:
                    running = false;
                    System.out.println(
                        "Thank you for using SmartShelf. Goodbye!"
                    );
                    break;

                default:
                    System.out.println("Invalid option.");
            }

            if (running) {
                pause();
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\nMAIN MENU");
        System.out.println("1. Add New Item");
        System.out.println("2. View Inventory and Total Valuation");
        System.out.println("3. Update Stock Quantity");
        System.out.println("4. Exit");
    }

    private static void addItem() {

        System.out.println("\nADD INVENTORY ITEM");
        System.out.println("1. Perishable Goods");
        System.out.println("2. Electronics");

        int type = readInt("Select item type: ", 1, 2);

        String id = readNonEmpty("Item ID: ");
        String name = readNonEmpty("Item name: ");

        int quantity = readInt("Quantity: ", 0, Integer.MAX_VALUE);

        double price = readDouble("Unit price: ", 0);

        try {

            Item item;

            if (type == 1) {

                LocalDate expiration =
                    readDate("Expiration date (YYYY-MM-DD): ");

                item = new PerishableItem(
                    id, name, quantity, price, expiration
                );

            } else {

                int warranty = readInt(
                    "Warranty in months: ", 0, Integer.MAX_VALUE
                );

                item = new ElectronicsItem(
                    id, name, quantity, price, warranty
                );
            }

            manager.addItem(item);

            System.out.println("Item added successfully.");

        } catch (IllegalArgumentException ex) {
 
            System.out.println(
                "Could not add item: " + ex.getMessage()
            );
        }
    }

    private static void updateStock() {

        System.out.println("\nUPDATE STOCK QUANTITY");

        if (manager.getItemCount() == 0) {
            System.out.println("There are no items to update.");
            return;
        }

        String id = readNonEmpty("Enter item ID: ");

        int quantity = readInt(
            "Enter new quantity: ", 0, Integer.MAX_VALUE
        );

        try {

            if (manager.updateStock(id, quantity)) {
                System.out.println(
                    "Stock quantity updated successfully."
                );
            } else {
                System.out.println("Item ID not found.");
            }

        } catch (IllegalArgumentException ex) {

            System.out.println(
                "Invalid update: " + ex.getMessage()
            );
        }
    }

    private static String readNonEmpty(String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                "Input cannot be empty. Please try again."
            );
        }
    }

    private static int readInt(
        String prompt, int min, int max
    ) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {

                int value = Integer.parseInt(input);

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println(
                    "Enter a whole number from " + min + " to " + max + "."
                );

            } catch (NumberFormatException ex) {

                System.out.println(
                    "Invalid input. Please enter a whole number."
                );
            }
        }
    }

    private static double readDouble(
        String prompt, double min
    ) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {

                double value = Double.parseDouble(input);

                if (Double.isFinite(value) && value >= min) {
                    return value;
                }

                System.out.println(
                    "Enter a valid number that is not negative."
                );

            } catch (NumberFormatException ex) {

                System.out.println(
                    "Invalid input. Please enter a number."
                );
            }
        }
    }

    private static LocalDate readDate(String prompt) {

        while (true) {

            String input = readNonEmpty(prompt);

            try {

                return LocalDate.parse(input);

            } catch (DateTimeParseException ex) {

                System.out.println(
                    "Invalid date. Use YYYY-MM-DD."
                );
            }
        }
    }

    private static void pause() {

        System.out.print(
            "\nPress Enter to return to the main menu..."
        );

        scanner.nextLine();
    }
}
