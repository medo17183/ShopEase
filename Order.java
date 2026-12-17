import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId, customerName;
    private ArrayList<OrderItem> items = new ArrayList<>();
    private OrderStatus status = OrderStatus.PENDING;
    private String paymentMethodName = "";
    private double paymentFee = 0, amountPaid = 0;

    public Order(String id, String customer) {
        if (customer == null || customer.trim().isEmpty()) throw new IllegalArgumentException("Customer name cannot be empty.");
        orderId = id;
        customerName = customer.trim();
    }

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public OrderStatus getStatus() { return status; }
    public String getPaymentMethodName() { return paymentMethodName; }
    public double getPaymentFee() { return paymentFee; }
    public double getAmountPaid() { return amountPaid; }
    public List<OrderItem> getItems() { return List.copyOf(items); }

    private void setStatus(OrderStatus next) {
        if (!status.canMoveTo(next))
            throw new IllegalStateException("Cannot move order " + orderId + " from " + status + " to " + next + ".");
        status = next;
    }

    public OrderItem addItem(Product p, int q) {
        if (status != OrderStatus.PENDING) throw new IllegalStateException("Items can only be changed while order is PENDING.");
        if (p == null) throw new IllegalArgumentException("Product cannot be null.");
        if (q < 1 || q > 50) throw new IllegalArgumentException("Quantity must be between 1 and 50.");

        for (OrderItem item : items) {
            if (item.getProduct().getId().equalsIgnoreCase(p.getId())) {
                item.addQuantity(q);
                return item;
            }
        }

        OrderItem item = new OrderItem(p, q);
        items.add(item);
        return item;
    }

    public void removeItem(String id) {
        if (status != OrderStatus.PENDING) throw new IllegalStateException("Order is not PENDING.");
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProduct().getId().equalsIgnoreCase(id.trim())) {
                items.remove(i);
                return;
            }
        }
        throw new IllegalArgumentException("Product " + id + " is not in order " + orderId + ".");
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) total += item.getTotal();
        return total;
    }

    public boolean pay(PaymentMethod method) {
        if (method == null) throw new IllegalArgumentException("Payment method cannot be null.");
        if (status != OrderStatus.PENDING) throw new IllegalStateException("Order must be PENDING.");
        if (items.isEmpty()) throw new IllegalStateException("Cannot pay for an empty order.");

        double total = calculateTotal();
        double fee = method.calculateFee(total);
        double amount = total + fee;

        if (!method.pay(amount)) return false;

        paymentMethodName = method.getName();
        paymentFee = fee;
        amountPaid = amount;
        setStatus(OrderStatus.PAID);
        return true;
    }

    public void ship() { setStatus(OrderStatus.SHIPPED); }
    public void deliver() { setStatus(OrderStatus.DELIVERED); }

    public double cancel() {
        double refund = 0;
        if (status == OrderStatus.PAID) refund = calculateTotal();
        setStatus(OrderStatus.CANCELLED);
        return refund;
    }
}
