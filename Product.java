public abstract class Product {
    private String id, name;
    private double basePrice;

    public Product(String id, String name, double basePrice) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Invalid product ID.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Invalid product name.");
        if (basePrice <= 0) throw new IllegalArgumentException("Price must be greater than 0.");
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }

    public void checkQuantity(int q) {
        if (q < 1) throw new IllegalArgumentException("Quantity must be at least 1.");
    }

    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();
}
