public class FragileProduct extends Product {
    private double packagingFee;

    public FragileProduct(String id, String name, double price, double fee) {
        super(id, name, price);
        if (fee < 0) throw new IllegalArgumentException("Packaging fee cannot be negative.");
        packagingFee = fee;
    }

    @Override
    public double calculateItemTotal(int q) {
        checkQuantity(q);
        return (getBasePrice() + packagingFee) * q;
    }

    @Override
    public String getPricingNote() {
        return "+ " + packagingFee + " packaging fee per unit";
    }
}
