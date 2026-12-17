public class CardPayment implements PaymentMethod {
    private String cardHolderName, cardNumber;
    private double availableLimit;

    public CardPayment(String name, String number, double limit) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Invalid card holder name.");
        if (number == null || !number.matches("\\d{16}")) throw new IllegalArgumentException("Card number must have 16 digits.");
        if (limit <= 0) throw new IllegalArgumentException("Limit must be greater than 0.");
        cardHolderName = name;
        cardNumber = number;
        availableLimit = limit;
    }

    public String getName() { return "Card ending " + cardNumber.substring(12); }
    public double calculateFee(double total) { return total * 0.02; }

    public boolean pay(double amount) {
        if (amount > availableLimit) return false;
        availableLimit -= amount;
        return true;
    }
}
