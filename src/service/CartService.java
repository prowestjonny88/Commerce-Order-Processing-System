package service;

import exception.InsufficientStockException;
import exception.ProductNotFoundException;
import model.CartItem;
import model.Product;
import model.ShoppingCart;
import util.ConsoleHelper;

import java.util.Optional;

/**
 * Service for shopping cart operations
 */
public class CartService {
    private InventoryService inventoryService;

    public CartService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /**
     * Add item to cart with stock validation
     */
    public void addItem(ShoppingCart cart, String productId, int quantity, ProductService productService) {
        try {
            // Validate product exists
            Product product = productService.getProductById(productId.toUpperCase());
            
            // Check existing quantity in cart
            Optional<CartItem> existingItem = cart.findItemByProductId(product.getId());
            int totalQuantity = quantity + existingItem.map(CartItem::getQuantity).orElse(0);
            
            // Validate stock
            if (!inventoryService.checkStock(product.getId(), totalQuantity)) {
                int available = inventoryService.getAvailableQuantity(product.getId());
                throw new InsufficientStockException(product.getId(), totalQuantity, available);
            }
            
            // Add to cart
            cart.addItem(product, quantity);
            ConsoleHelper.printSuccess(String.format("Added %d x %s to cart", quantity, product.getName()));
            System.out.printf("Cart total: $%.2f\n", cart.getTotal());
            
        } catch (ProductNotFoundException e) {
            ConsoleHelper.printError(e.getMessage());
        } catch (InsufficientStockException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    /**
     * Remove item from cart
     */
    public void removeItem(ShoppingCart cart, String productId) {
        if (cart.removeItem(productId.toUpperCase())) {
            ConsoleHelper.printSuccess("Item removed from cart");
        } else {
            ConsoleHelper.printError("Item not found in cart: " + productId);
        }
    }

    /**
     * Update item quantity in cart
     */
    public void updateQuantity(ShoppingCart cart, String productId, int newQuantity) {
        String upperProductId = productId.toUpperCase();
        
        if (newQuantity <= 0) {
            removeItem(cart, upperProductId);
            return;
        }
        
        Optional<CartItem> item = cart.findItemByProductId(upperProductId);
        if (item.isEmpty()) {
            ConsoleHelper.printError("Item not found in cart: " + productId);
            return;
        }
        
        // Validate stock for new quantity
        if (!inventoryService.checkStock(upperProductId, newQuantity)) {
            int available = inventoryService.getAvailableQuantity(upperProductId);
            ConsoleHelper.printError(String.format(
                "Insufficient stock. Available: %d, Requested: %d", available, newQuantity));
            return;
        }
        
        cart.updateItemQuantity(upperProductId, newQuantity);
        ConsoleHelper.printSuccess(String.format("Updated quantity to %d", newQuantity));
        System.out.printf("Cart total: $%.2f\n", cart.getTotal());
    }

    /**
     * Display cart contents
     */
    public void displayCart(ShoppingCart cart) {
        if (cart.isEmpty()) {
            ConsoleHelper.printInfo("Your cart is empty.");
            return;
        }
        
        System.out.println(cart.toString());
    }

    /**
     * Get cart total
     */
    public double getCartTotal(ShoppingCart cart) {
        return cart.getTotal();
    }

    /**
     * Clear cart
     */
    public void clearCart(ShoppingCart cart) {
        cart.clear();
        ConsoleHelper.printSuccess("Cart cleared");
    }

    /**
     * Validate all cart items have sufficient stock
     */
    public boolean validateCartStock(ShoppingCart cart) {
        for (CartItem item : cart.getItems()) {
            if (!inventoryService.checkStock(item.getProductId(), item.getQuantity())) {
                return false;
            }
        }
        return true;
    }
}
