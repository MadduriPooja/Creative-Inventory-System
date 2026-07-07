import java.util.HashMap;
import java.util.Scanner;

public class CreativeInventorySystem {
    private HashMap<String, Item> inventory = new HashMap<>();

    // Add item to inventory
    public void addItem(String id, Item item) {
        inventory.put(id, item);
    }

    // Recursive search by category
    public void searchByCategory(String category, String[] keys, int index) {
        if (index >= keys.length) return; // base case
        Item current = inventory.get(keys[index]);
        if (current != null && current.getCategory().equalsIgnoreCase(category)) {
            System.out.println(keys[index] + " -> " + current);
        }
        searchByCategory(category, keys, index + 1); // recursive step
    }

    // Display all items
    public void displayInventory() {
        System.out.println("======================================");
        System.out.println(" Item ID     | Name        | Category | Qty ");
        System.out.println("======================================");
        for (String id : inventory.keySet()) {
            Item item = inventory.get(id);
            System.out.printf(" %-10s | %-10s | %-8s | %-3d \n",
                    id, item.getName(), item.getCategory(), item.getQuantity());
        }
        System.out.println("======================================");
    }

    // Menu-driven system
    public void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Creative Inventory System ---");
            System.out.println("1. Add Item");
            System.out.println("2. Display Inventory");
            System.out.println("3. Search by Category");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Item ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    sc.nextLine();
                    addItem(id, new Item(name, category, qty));
                    System.out.println("Item added!");
                    break;
                case 2:
                    displayInventory();
                    break;
                case 3:
                    System.out.print("Enter Category to search: ");
                    String cat = sc.nextLine();
                    String[] keys = inventory.keySet().toArray(new String[0]);
                    searchByCategory(cat, keys, 0);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {
        CreativeInventorySystem system = new CreativeInventorySystem();
        system.start();
    }
}
