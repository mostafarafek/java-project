import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShopManager manager = new ShopManager();
        Cart cart = new Cart();

        manager.addProduct(new Product(1, "Laptop", 800.0, 5));
        manager.addProduct(new Product(2, "Phone", 500.0, 10));
        manager.addProduct(new Product(3, "Headphones", 150.0, 15));

        while (true) {
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Remove from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Save Cart");
            System.out.println("6. Load Cart");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                for (Product p : manager.getAllProducts()) {
                    System.out.println(p.getId() + " - " + p.getName() + " - $" + p.getPrice() + " - Stock: " + p.getStock());
                }
            } else if (choice == 2) {
                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();
                if (manager.isAvailable(id, qty)) {
                    Product p = manager.getProduct(id);
                    cart.addItem(p, qty);
                    manager.reduceStock(id, qty);
                } else {
                    System.out.println("Not enough stock.");
                }
            } else if (choice == 3) {
                System.out.print("Enter Product ID to remove: ");
                int id = sc.nextInt();
                cart.removeItem(id);
            } else if (choice == 4) {
                for (CartItem item : cart.getItems()) {
                    System.out.println(item.getProduct().getName() + " x" + item.getQuantity() + " = $" + item.getTotalPrice());
                }
                System.out.println("Total: $" + cart.calculateTotal());
            } else if (choice == 5) {
                try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("cart.dat"))) {
                    out.writeObject(new ArrayList<>(cart.getItems()));
                    System.out.println("Cart saved.");
                } catch (IOException e) {
                    System.out.println("Error saving cart.");
                }
            } else if (choice == 6) {
                try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("cart.dat"))) {
                    List<CartItem> items = (List<CartItem>) in.readObject();
                    for (CartItem item : items) {
                        cart.addItem(item.getProduct(), item.getQuantity());
                    }
                    System.out.println("Cart loaded.");
                } catch (IOException | ClassNotFoundException e) {
                    System.out.println("Error loading cart.");
                }
            } else if (choice == 0) {
                break;
            }
        }
        sc.close();
    }
}