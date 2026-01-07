package model;

import enums.OrderStatus;
import enums.PaymentMethod;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Order entity representing a confirmed purchase
 */
public class Order {
    private static final double TAX_RATE = 0.10;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String id;
    private String customerId;
    private List<OrderItem> items;
    private OrderStatus status;
    private double subtotal;
    private double tax;
    private double total;
    private PaymentMethod paymentMethod;
    private String paymentId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Order(String id, String customerId, List<CartItem> cartItems, PaymentMethod paymentMethod) {
        this.id = id;
        this.customerId = customerId;
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.paymentMethod = paymentMethod;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();

        // Convert cart items to order items
        for (CartItem cartItem : cartItems) {
            items.add(OrderItem.fromCartItem(cartItem));
        }

        // Calculate totals
        calculateTotals();
    }

    /**
     * Calculate subtotal, tax, and total
     */
    private void calculateTotals() {
        this.subtotal = items.stream()
            .mapToDouble(OrderItem::getTotalPrice)
            .sum();
        this.tax = subtotal * TAX_RATE;
        this.total = subtotal + tax;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getTax() {
        return tax;
    }

    public double getTotal() {
        return total;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // Setters
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    /**
     * Update order status with validation
     * @return true if status was updated, false if transition not allowed
     */
    public boolean updateStatus(OrderStatus newStatus) {
        if (status.canTransitionTo(newStatus)) {
            this.status = newStatus;
            this.updatedAt = LocalDateTime.now();
            return true;
        }
        return false;
    }

    /**
     * Check if order can be cancelled
     */
    public boolean canCancel() {
        return status.canCancel();
    }

    /**
     * Cancel the order
     */
    public boolean cancel() {
        if (canCancel()) {
            this.status = OrderStatus.CANCELLED;
            this.updatedAt = LocalDateTime.now();
            return true;
        }
        return false;
    }

    /**
     * Get summary line for order list display
     */
    public String toSummaryString() {
        return String.format("| %-10s | %-10s | %-12s | $%9.2f | %s |",
            id, customerId, status.getDisplayName(), total, createdAt.format(DATE_FORMAT));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("═".repeat(70)).append("\n");
        sb.append(String.format("ORDER: %s\n", id));
        sb.append("═".repeat(70)).append("\n");
        sb.append(String.format("Customer ID: %s\n", customerId));
        sb.append(String.format("Status: %s (%s)\n", status.getDisplayName(), status.getDescription()));
        sb.append(String.format("Payment Method: %s\n", paymentMethod.getDisplayName()));
        if (paymentId != null) {
            sb.append(String.format("Payment ID: %s\n", paymentId));
        }
        sb.append(String.format("Created: %s\n", createdAt.format(DATE_FORMAT)));
        sb.append(String.format("Updated: %s\n", updatedAt.format(DATE_FORMAT)));
        sb.append("\n");
        
        // Items header
        sb.append("-".repeat(70)).append("\n");
        sb.append(String.format("| %-8s | %-20s | %5s | %9s | %10s |\n",
            "ID", "Product", "Qty", "Price", "Total"));
        sb.append("-".repeat(70)).append("\n");
        
        // Items
        for (OrderItem item : items) {
            sb.append(item.toString()).append("\n");
        }
        
        // Totals
        sb.append("-".repeat(70)).append("\n");
        sb.append(String.format("Subtotal: $%.2f\n", subtotal));
        sb.append(String.format("Tax (10%%): $%.2f\n", tax));
        sb.append(String.format("TOTAL: $%.2f\n", total));
        sb.append("═".repeat(70)).append("\n");
        
        return sb.toString();
    }
}
