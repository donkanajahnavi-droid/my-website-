import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Map<Integer, Product> products = new HashMap<>();
    private static final ShoppingCart cart = new ShoppingCart();

    public static void main(String[] args) {
        loadProducts();

        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("\n===== ONLINE SHOPPING CART MANAGEMENT =====");
                System.out.println("1. Display Products");
                System.out.println("2. Add Product to Cart");
                System.out.println("3. View Shopping Cart");
                System.out.println("4. Update Product Quantity");
                System.out.println("5. Remove Product from Cart");
                System.out.println("6. Checkout and Order Summary");
                System.out.println("0. Exit");
                choice = readInteger(sc, "Enter your choice: ");

                switch (choice) {
                    case 1 -> displayProducts();
                    case 2 -> addProduct(sc);
                    case 3 -> cart.displayCart();
                    case 4 -> updateProduct(sc);
                    case 5 -> removeProduct(sc);
                    case 6 -> checkout();
                    case 0 -> System.out.println("Thank you for shopping.");
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 0);
        }
    }

    private static void loadProducts() {
        products.put(101, new Product(101, "Notebook", 60.00, 20));
        products.put(102, new Product(102, "Pen", 15.00, 50));
        products.put(103, new Product(103, "USB Drive", 450.00, 10));
        products.put(104, new Product(104, "Headphones", 799.00, 8));
        products.put(105, new Product(105, "Water Bottle", 120.00, 15));
        products.put(106, new Product(106, "School Bag", 650.00, 12));
    }

    private static void displayProducts() {
        System.out.println("\n------------- PRODUCT LIST --------------");
        System.out.printf("%-5s %-20s %-12s %-8s%n",
                "ID", "Product", "Price", "Stock");
        for (Product product : products.values()) {
            System.out.printf("%-5d %-20s Rs. %-8.2f %-8d%n",
                    product.getId(), product.getName(),
                    product.getPrice(), product.getStock());
        }
    }

    private static void addProduct(Scanner sc) {
        displayProducts();
        int id = readInteger(sc, "Enter product ID: ");
        Product product = products.get(id);
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        int quantity = readInteger(sc, "Enter quantity: ");
        if (cart.addProduct(product, quantity)) {
            System.out.println("Product added to shopping cart.");
        } else {
            System.out.println("Unable to add product. Check quantity and stock.");
        }
    }

    private static void updateProduct(Scanner sc) {
        int id = readInteger(sc, "Enter product ID to update: ");
        int quantity = readInteger(sc, "Enter new quantity (0 to remove): ");
        if (cart.updateQuantity(id, quantity)) {
            System.out.println("Shopping cart updated.");
        } else {
            System.out.println("Item not found or requested stock is unavailable.");
        }
    }

    private static void removeProduct(Scanner sc) {
        int id = readInteger(sc, "Enter product ID to remove: ");
        if (cart.removeProduct(id)) {
            System.out.println("Product removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    private static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cannot checkout. Shopping cart is empty.");
            return;
        }
        System.out.println("\n============== ORDER SUMMARY ==============");
        cart.displayCart();
        System.out.println("Demo checkout completed; no online payment is processed.");
        cart.clearCart();
    }

    private static int readInteger(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) return sc.nextInt();
            System.out.println("Please enter a valid whole number.");
            sc.next();
        }
    }
}
