public class CashOnDelivery implements PaymentMethod {
    public String getName() { return "Cash on Delivery"; }
    public double calculateFee(double total) { return 25; }
    public boolean pay(double amount) { return amount <= 5000; }
}
