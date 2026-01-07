package service;

import exception.InsufficientStockException;
import exception.ProductNotFoundException;
import model.Product;
import repository.ProductRepository;
import util.ConsoleHelper;

import java.util.List;

/**
 * Service for inventory/stock management
 */
public class InventoryService {
    private ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Check if product has sufficient stock
     */
    public boolean checkStock(String productId, int quantity) {
        Product product = getProduct(productId);
        return product.hasStock(quantity);
    }

    /**
     * Get available stock quantity
     */
    public int getAvailableQuantity(String productId) {
        Product product = getProduct(productId);
        return product.getStockQuantity();
    }

    /**
     * Deduct stock (when order is confirmed)
     * @throws InsufficientStockException if not enough stock
     */
    public void deductStock(String productId, int quantity) {
        Product product = getProduct(productId);
        
        if (!product.hasStock(quantity)) {
            throw new InsufficientStockException(productId, quantity, product.getStockQuantity());
        }
        
        product.deductStock(quantity);
    }

    /**
     * Restore stock (when order is cancelled)
     */
    public void restoreStock(String productId, int quantity) {
        Product product = getProduct(productId);
        product.restoreStock(quantity);
    }

    /**
     * Validate stock for multiple items
     * @return true if all items have sufficient stock
     */
    public boolean validateStock(String productId, int quantity) {
        try {
            Product product = getProduct(productId);
            return product.hasStock(quantity);
        } catch (ProductNotFoundException e) {
            return false;
        }
    }

    /**
     * Display inventory status for all products
     */
    public void displayInventory(ProductService productService) {
        List<Product> products = productService.getAllProducts();
        
        if (products.isEmpty()) {
            ConsoleHelper.printInfo("No products in inventory.");
            return;
        }

        System.out.println("-".repeat(60));
        System.out.printf("| %-8s | %-25s | %10s | %8s |\n", 
            "ID", "Name", "Stock", "Status");
        System.out.println("-".repeat(60));
        
        for (Product product : products) {
            String status = getStockStatus(product.getStockQuantity());
            System.out.printf("| %-8s | %-25s | %10d | %8s |\n",
                product.getId(), 
                product.getName(),
                product.getStockQuantity(),
                status);
        }
        
        System.out.println("-".repeat(60));
    }

    /**
     * Get stock status label
     */
    private String getStockStatus(int quantity) {
        if (quantity == 0) {
            return "OUT";
        } else if (quantity <= 5) {
            return "LOW";
        } else if (quantity <= 20) {
            return "MEDIUM";
        } else {
            return "HIGH";
        }
    }

    /**
     * Get product from repository
     */
    private Product getProduct(String productId) {
        return productRepository.findById(productId)
            .orElseThrow(() -> new ProductNotFoundException(productId));
    }
}
