package exception;

/**
 * Exception thrown when attempting to order/reserve more than available stock
 */
public class InsufficientStockException extends RuntimeException {
    private String productId;
    private int requested;
    private int available;

    public InsufficientStockException(String productId, int requested, int available) {
        super(String.format("Insufficient stock for product %s. Requested: %d, Available: %d",
            productId, requested, available));
        this.productId = productId;
        this.requested = requested;
        this.available = available;
    }

    public String getProductId() {
        return productId;
    }

    public int getRequested() {
        return requested;
    }

    public int getAvailable() {
        return available;
    }
}
