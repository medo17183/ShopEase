public class BulkProduct extends Product {
    private int bulkThreshold;
    private double discountPercent;

    public BulkProduct(String id, String name, double price, int threshold, double discount) {
        super(id, name, price);
        if (threshold < 2) throw new IllegalArgumentException("Threshold must be at least 2.");
        if (discount <= 0 || discount > 50) throw new IllegalArgumentException("Invalid discount.");
        bulkThreshold = threshold;
        discountPercent = discount;
    }

    @Override
    public double calculateItemTotal(int q) {
        checkQuantity(q);
        double total = getBasePrice() * q;
        if (q >= bulkThreshold) total = total - total * discountPercent / 100;
        return total;
    }

    @Override
    public String getPricingNote() {
        return discountPercent + "% off when buying " + bulkThreshold + " or more";
    }
}
