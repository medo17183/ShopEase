public class WalletPayment implements PaymentMethod {
    private String phoneNumber;
    private double balance;

    public WalletPayment(String phone, double balance) {
        if (phone == null || !phone.matches("01\\d{9}")) throw new IllegalArgumentException("Phone must be 11 digits and start with 01.");
        if (balance < 0) throw new IllegalArgumentException("Balance cannot be negative.");
        phoneNumber = phone;
        this.balance = balance;
    }

    public String getName() { return "Wallet " + phoneNumber; }
    public double calculateFee(double total) { return 0; }

    public boolean pay(double amount) {
        if (balance < amount) return false;
        balance -= amount;
        return true;
    }
}
