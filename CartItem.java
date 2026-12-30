public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException("Product and positive quantity are required.");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getLineTotal() { return product.getPrice() * quantity; }

    public void displayItem() {
        System.out.printf("%-5d %-18s %-8d Rs. %-9.2f Rs. %.2f%n",
                product.getId(), product.getName(), quantity,
                product.getPrice(), getLineTotal());
    }
}
