package service;

import exception.ProductNotFoundException;
import model.Product;
import repository.ProductRepository;
import util.ConsoleHelper;

import java.util.List;
import java.util.Optional;

/**
 * Service for product operations
 */
public class ProductService {
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Initialize sample products for demo
     */
    public void initializeSampleProducts() {
        productRepository.save(new Product("PROD-001", "Laptop", 
            "High-performance laptop with 16GB RAM", 999.99, 10));
        productRepository.save(new Product("PROD-002", "Wireless Mouse", 
            "Ergonomic wireless mouse", 29.99, 50));
        productRepository.save(new Product("PROD-003", "Keyboard", 
            "Mechanical gaming keyboard", 79.99, 30));
        productRepository.save(new Product("PROD-004", "Monitor", 
            "27-inch 4K monitor", 299.99, 15));
        productRepository.save(new Product("PROD-005", "USB Cable", 
            "USB-C charging cable", 9.99, 100));
    }

    /**
     * Get all products
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get product by ID
     */
    public Product getProductById(String productId) {
        return productRepository.findById(productId)
            .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    /**
     * Find product by ID (returns Optional)
     */
    public Optional<Product> findById(String productId) {
        return productRepository.findById(productId);
    }

    /**
     * Search products by name
     */
    public List<Product> searchByName(String keyword) {
        return productRepository.findByNameContaining(keyword);
    }

    /**
     * Search product by ID or name
     */
    public void searchProduct(String keyword) {
        // First try exact ID match
        Optional<Product> byId = productRepository.findById(keyword.toUpperCase());
        if (byId.isPresent()) {
            System.out.println("\nFound by ID:");
            System.out.println(byId.get().toDetailedString());
            return;
        }

        // Then try name search
        List<Product> byName = productRepository.findByNameContaining(keyword);
        if (byName.isEmpty()) {
            ConsoleHelper.printError("No products found matching: " + keyword);
        } else {
            System.out.println("\nFound " + byName.size() + " product(s):");
            ConsoleHelper.printProductHeader();
            byName.forEach(p -> System.out.println(p.toString()));
            ConsoleHelper.printProductFooter();
        }
    }

    /**
     * Display all products
     */
    public void displayAllProducts() {
        List<Product> products = productRepository.findAll();
        if (products.isEmpty()) {
            ConsoleHelper.printInfo("No products available.");
            return;
        }

        ConsoleHelper.printProductHeader();
        products.forEach(p -> System.out.println(p.toString()));
        ConsoleHelper.printProductFooter();
        System.out.println("Total: " + products.size() + " product(s)");
    }

    /**
     * Check if product exists
     */
    public boolean productExists(String productId) {
        return productRepository.existsById(productId);
    }
}
