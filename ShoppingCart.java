import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();

    public boolean addProduct(Product product, int quantity) {
        if (product == null || !product.hasStock(quantity)) return false;

        for (CartItem item : items) {
            if (item.getProduct().getId() == product.getId()) {
                int updatedQuantity = item.getQuantity() + quantity;
                if (!product.hasStock(updatedQuantity)) return false;
                item.setQuantity(updatedQuantity);
                return true;
            }
        }

        items.add(new CartItem(product, quantity));
        return true;
    }

    // A quantity of zero removes the item.
    public boolean updateQuantity(int productId, int quantity) {
        if (quantity < 0) return false;
        if (quantity == 0) return removeProduct(productId);

        for (CartItem item : items) {
            if (item.getProduct().getId() == productId) {
                if (!item.getProduct().hasStock(quantity)) return false;
                item.setQuantity(quantity);
                return true;
            }
        }
        return false;
    }

    public boolean removeProduct(int productId) {
        Iterator<CartItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            if (item.getProduct().getId() == productId) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (CartItem item : items) total += item.getLineTotal();
        return total;
    }

    public boolean isEmpty() { return items.isEmpty(); }

    public void displayCart() {
        System.out.println("\n------------- SHOPPING CART -------------");
        if (items.isEmpty()) {
            System.out.println("Shopping cart is empty.");
            return;
        }

        System.out.printf("%-5s %-18s %-8s %-12s %-10s%n",
                "ID", "Product", "Quantity", "Price", "Total");
        for (CartItem item : items) item.displayItem();
        System.out.println("-----------------------------------------");
        System.out.printf("Grand Total: Rs. %.2f%n", calculateTotal());
    }

    public void clearCart() { items.clear(); }
}
