import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static Store store = new Store();

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0) {
            menu();
            try {
                choice = Integer.parseInt(read("Choose: "));

                switch (choice) {
                    case 1: showProducts(); break;
                    case 2: createOrder(); break;
                    case 3: addItem(); break;
                    case 4: removeItem(); break;
                    case 5: showOrder(); break;
                    case 6: payOrder(); break;
                    case 7: shipOrder(); break;
                    case 8: deliverOrder(); break;
                    case 9: cancelOrder(); break;
                    case 10: showOrders(); break;
                    case 0: System.out.println("Goodbye!"); break;
                    default: System.out.println("Error: Invalid option. Please choose a number from the menu.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static String read(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    private static double readDouble(String message) {
        return Double.parseDouble(read(message));
    }

    private static void menu() {
        System.out.println("\n===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
    }

    private static void showProducts() {
        for (Product p : store.getCatalog())
            System.out.println(p.getId() + " | " + p.getName() + " | " + money(p.getBasePrice()) + " | " + p.getPricingNote());
    }

    private static void createOrder() {
        Order o = store.createOrder(read("Customer name: "));
        System.out.println("Order " + o.getOrderId() + " created. Status: " + o.getStatus());
    }

    private static void addItem() {
        Order o = store.findOrder(read("Order ID: "));
        Product p = store.findProduct(read("Product ID: "));
        int q = Integer.parseInt(read("Quantity: "));
        OrderItem item = o.addItem(p, q);
        System.out.println("Added " + p.getName() + ". Quantity: " + item.getQuantity() + ", total: " + money(item.getTotal()));
    }

    private static void removeItem() {
        Order o = store.findOrder(read("Order ID: "));
        String id = read("Product ID: ");
        o.removeItem(id);
        System.out.println("Product removed. New total: " + money(o.calculateTotal()));
    }

    private static void showOrder() {
        Order o = store.findOrder(read("Order ID: "));
        System.out.println(o.getOrderId() + " | " + o.getCustomerName());
        System.out.println("Status: " + o.getStatus() + " - " + o.getStatus().getLabel());
        if (o.getItems().isEmpty()) System.out.println("(no items yet)");
        for (OrderItem item : o.getItems())
            System.out.println(item.getProduct().getName() + " x " + item.getQuantity() + " = " + money(item.getTotal()));
        System.out.println("Order Total: " + money(o.calculateTotal()));
        if (!o.getPaymentMethodName().isEmpty())
            System.out.println("Paid with " + o.getPaymentMethodName() + ", fee: " + money(o.getPaymentFee())
                    + ", charged: " + money(o.getAmountPaid()));
    }

    private static void payOrder() {
        Order o = store.findOrder(read("Order ID: "));
        System.out.println("Total: " + money(o.calculateTotal()));
        System.out.println("1. Cash  2. Card  3. Wallet");
        int c = Integer.parseInt(read("Choose payment: "));
        PaymentMethod method;

        if (c == 1) method = new CashOnDelivery();
        else if (c == 2) method = new CardPayment(read("Card holder: "), read("Card number: "), readDouble("Card limit: "));
        else if (c == 3) method = new WalletPayment(read("Phone: "), readDouble("Wallet balance: "));
        else throw new IllegalArgumentException("Invalid payment method.");

        if (o.pay(method))
            System.out.println("Payment successful. Fee: " + money(o.getPaymentFee()) + ", charged: " + money(o.getAmountPaid()));
        else
            System.out.println("Payment declined. Order is still PENDING.");
    }

    private static void shipOrder() {
        Order o = store.findOrder(read("Order ID: "));
        o.ship();
        System.out.println("Order is now SHIPPED.");
    }

    private static void deliverOrder() {
        Order o = store.findOrder(read("Order ID: "));
        o.deliver();
        System.out.println("Order is now DELIVERED.");
    }

    private static void cancelOrder() {
        Order o = store.findOrder(read("Order ID: "));
        double refund = o.cancel();
        System.out.println("Order CANCELLED. Refund: " + money(refund));
    }

    private static void showOrders() {
        if (store.getAllOrders().isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        for (Order o : store.getAllOrders())
            System.out.println(o.getOrderId() + " | " + o.getCustomerName() + " | "
                    + o.getItems().size() + " lines | " + money(o.calculateTotal()) + " | " + o.getStatus());
    }

    private static String money(double amount) {
        return String.format("%.2f", amount);
    }
}
