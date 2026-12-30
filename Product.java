public class Product {
    private final int id;
    private final String name;
    private final double price;
    private int stock;

    public Product(int id, String name, double price, int stock) {
        if (id <= 0 || name == null || name.isBlank() || price < 0 || stock < 0) {
            throw new IllegalArgumentException("Invalid product details.");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public boolean hasStock(int quantity) {
        return quantity > 0 && quantity <= stock;
    }

    public void increaseStock(int quantity) {
        if (quantity > 0) stock += quantity;
    }

    public boolean reduceStock(int quantity) {
        if (!hasStock(quantity)) return false;
        stock -= quantity;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-20s Rs. %-8.2f Stock: %d",
                id, name, price, stock);
    }
}
