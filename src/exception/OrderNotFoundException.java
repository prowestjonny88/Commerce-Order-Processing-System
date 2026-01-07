package exception;

/**
 * Exception thrown when an order is not found
 */
public class OrderNotFoundException extends RuntimeException {
    private String orderId;

    public OrderNotFoundException(String orderId) {
        super(String.format("Order not found: %s", orderId));
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }
}
