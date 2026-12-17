public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("Product cannot be null.");
        if (quantity < 1 || quantity > 50) throw new IllegalArgumentException("Quantity must be between 1 and 50.");
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return product.calculateItemTotal(quantity); }

    public void addQuantity(int q) {
        if (quantity + q > 50) throw new IllegalArgumentException("Quantity cannot be more than 50.");
        quantity += q;
    }
}
