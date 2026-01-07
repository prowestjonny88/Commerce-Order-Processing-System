package enums;

/**
 * Order status enumeration with valid transitions
 * Flow: PENDING → CONFIRMED → SHIPPED → DELIVERED
 *       PENDING/CONFIRMED can be CANCELLED
 */
public enum OrderStatus {
    PENDING("Pending", "Order placed, awaiting confirmation"),
    CONFIRMED("Confirmed", "Order confirmed, preparing for shipment"),
    SHIPPED("Shipped", "Order has been shipped"),
    DELIVERED("Delivered", "Order has been delivered"),
    CANCELLED("Cancelled", "Order has been cancelled");

    private final String displayName;
    private final String description;

    OrderStatus(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Check if transition to new status is valid
     */
    public boolean canTransitionTo(OrderStatus newStatus) {
        return switch (this) {
            case PENDING -> newStatus == CONFIRMED || newStatus == CANCELLED;
            case CONFIRMED -> newStatus == SHIPPED || newStatus == CANCELLED;
            case SHIPPED -> newStatus == DELIVERED;
            case DELIVERED, CANCELLED -> false; // Terminal states
        };
    }

    /**
     * Check if order can be cancelled from current status
     */
    public boolean canCancel() {
        return this == PENDING || this == CONFIRMED;
    }
}
