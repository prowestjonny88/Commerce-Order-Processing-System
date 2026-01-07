package model;

/**
 * OrderItem represents a line item in an order
 * (snapshot of product at time of order)
 */
public class OrderItem {
    private String productId;
    private String productName;
    private int quantity;
    private double unitPrice;

    public OrderItem(String productId, String productName, int quantity, double unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    /**
     * Create OrderItem from CartItem
     */
    public static OrderItem fromCartItem(CartItem cartItem) {
        return new OrderItem(
            cartItem.getProductId(),
            cartItem.getProductName(),
            cartItem.getQuantity(),
            cartItem.getUnitPrice()
        );
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    /**
     * Calculate total price for this order item
     */
    public double getTotalPrice() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format("| %-8s | %-20s | %5d | $%8.2f | $%9.2f |",
            productId, productName, quantity, unitPrice, getTotalPrice());
    }
}
