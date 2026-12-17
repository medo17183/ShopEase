public class RegularProduct extends Product {
    public RegularProduct(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculateItemTotal(int q) {
        checkQuantity(q);
        return getBasePrice() * q;
    }

    @Override
    public String getPricingNote() { return "Standard price"; }
}
