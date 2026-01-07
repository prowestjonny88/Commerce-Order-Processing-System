package model;

/**
 * Product entity representing an item available for purchase
 */
public class Product {
    private String id;
    private String name;
    private String description;
    private double price;
    private int stockQuantity;

    public Product(String id, String name, String description, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    /**
     * Check if product has sufficient stock
     */
    public boolean hasStock(int quantity) {
        return stockQuantity >= quantity;
    }

    /**
     * Deduct stock quantity
     */
    public void deductStock(int quantity) {
        if (hasStock(quantity)) {
            stockQuantity -= quantity;
        }
    }

    /**
     * Restore stock quantity (for cancelled orders)
     */
    public void restoreStock(int quantity) {
        stockQuantity += quantity;
    }

    @Override
    public String toString() {
        return String.format("| %-8s | %-20s | $%8.2f | %5d |", 
            id, name, price, stockQuantity);
    }

    /**
     * Detailed product display
     */
    public String toDetailedString() {
        return String.format(
            "ID: %s\nName: %s\nDescription: %s\nPrice: $%.2f\nStock: %d",
            id, name, description, price, stockQuantity
        );
    }
}
