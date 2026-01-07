package model;

/**
 * CartItem represents a product with quantity in a shopping cart
 */
public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getters
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getProductId() {
        return product.getId();
    }

    public String getProductName() {
        return product.getName();
    }

    public double getUnitPrice() {
        return product.getPrice();
    }

    /**
     * Calculate total price for this cart item
     */
    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    // Setters
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Increase quantity by specified amount
     */
    public void addQuantity(int amount) {
        this.quantity += amount;
    }

    @Override
    public String toString() {
        return String.format("| %-8s | %-20s | %5d | $%8.2f | $%9.2f |",
            product.getId(), product.getName(), quantity, product.getPrice(), getTotalPrice());
    }
}
