package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * ShoppingCart holds items before checkout
 */
public class ShoppingCart {
    private String id;
    private String customerId;
    private List<CartItem> items;
    private LocalDateTime createdAt;

    public ShoppingCart(String customerId) {
        this.id = "CART-" + System.currentTimeMillis();
        this.customerId = customerId;
        this.items = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items); // Return copy for immutability
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Add item to cart or update quantity if already exists
     */
    public void addItem(Product product, int quantity) {
        Optional<CartItem> existingItem = findItemByProductId(product.getId());
        
        if (existingItem.isPresent()) {
            existingItem.get().addQuantity(quantity);
        } else {
            items.add(new CartItem(product, quantity));
        }
    }

    /**
     * Remove item from cart by product ID
     */
    public boolean removeItem(String productId) {
        return items.removeIf(item -> item.getProductId().equals(productId));
    }

    /**
     * Update quantity for a specific product
     */
    public boolean updateItemQuantity(String productId, int newQuantity) {
        Optional<CartItem> item = findItemByProductId(productId);
        if (item.isPresent()) {
            if (newQuantity <= 0) {
                return removeItem(productId);
            }
            item.get().setQuantity(newQuantity);
            return true;
        }
        return false;
    }

    /**
     * Find cart item by product ID
     */
    public Optional<CartItem> findItemByProductId(String productId) {
        return items.stream()
            .filter(item -> item.getProductId().equals(productId))
            .findFirst();
    }

    /**
     * Calculate subtotal (before tax)
     */
    public double getSubtotal() {
        return items.stream()
            .mapToDouble(CartItem::getTotalPrice)
            .sum();
    }

    /**
     * Calculate tax (10% of subtotal)
     */
    public double getTax() {
        return getSubtotal() * 0.10;
    }

    /**
     * Calculate total (subtotal + tax)
     */
    public double getTotal() {
        return getSubtotal() + getTax();
    }

    /**
     * Get total number of items in cart
     */
    public int getItemCount() {
        return items.stream()
            .mapToInt(CartItem::getQuantity)
            .sum();
    }

    /**
     * Check if cart is empty
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * Clear all items from cart
     */
    public void clear() {
        items.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Cart ID: %s | Customer: %s | Items: %d\n", 
            id, customerId, getItemCount()));
        sb.append("-".repeat(70)).append("\n");
        sb.append(String.format("| %-8s | %-20s | %5s | %9s | %10s |\n", 
            "ID", "Name", "Qty", "Price", "Total"));
        sb.append("-".repeat(70)).append("\n");
        
        for (CartItem item : items) {
            sb.append(item.toString()).append("\n");
        }
        
        sb.append("-".repeat(70)).append("\n");
        sb.append(String.format("Subtotal: $%.2f\n", getSubtotal()));
        sb.append(String.format("Tax (10%%): $%.2f\n", getTax()));
        sb.append(String.format("TOTAL: $%.2f\n", getTotal()));
        
        return sb.toString();
    }
}
