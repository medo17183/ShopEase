public interface PaymentMethod {
    String getName();
    double calculateFee(double total);
    boolean pay(double amount);
}
