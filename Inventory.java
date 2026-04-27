// Inventory.java
import java.util.ArrayList;
import java.util.Scanner;

public class Inventory {
    private ArrayList<Item> items = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addItem() {
        System.out.print("Enter Item ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Item Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Quantity: ");
        int qty = scanner.nextInt();
        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        items.add(new Item(id, name, qty, price));
        System.out.println("Item added!");
    }

    public void removeItem() {
        System.out.print("Enter Item ID to remove: ");
        String id = scanner.nextLine();
        items.removeIf(item -> item.getItemId().equals(id));
        System.out.println("Item removed!");
    }

    public void updateQuantity() {
        System.out.print("Enter Item ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter new quantity: ");
        int qty = scanner.nextInt();
        scanner.nextLine();
        for (Item item : items) {
            if (item.getItemId().equals(id)) {
                item.setQuantity(qty);
                System.out.println("Quantity updated!");
                return;
            }
        }
        System.out.println("Item not found!");
    }

    public void searchItem() {
        System.out.print("Search by ID or Name? (id/name): ");
        String choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("id")) {
            System.out.print("Enter ID: ");
            String id = scanner.nextLine();
            items.stream().filter(i -> i.getItemId().equals(id)).forEach(System.out::println);
        } else {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            items.stream().filter(i -> i.getItemName().equalsIgnoreCase(name)).forEach(System.out::println);
        }
    }

    public void displayItems() {
        items.forEach(System.out::println);
    }
}