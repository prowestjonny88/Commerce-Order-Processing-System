package repository;

import model.Product;

import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory repository for Product entities
 */
public class ProductRepository {
    private Map<String, Product> products = new HashMap<>();

    /**
     * Save a product
     */
    public void save(Product product) {
        products.put(product.getId(), product);
    }

    /**
     * Find product by ID
     */
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    /**
     * Find all products
     */
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    /**
     * Find products by name (case-insensitive partial match)
     */
    public List<Product> findByNameContaining(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return products.values().stream()
            .filter(p -> p.getName().toLowerCase().contains(lowerKeyword))
            .collect(Collectors.toList());
    }

    /**
     * Check if product exists
     */
    public boolean existsById(String id) {
        return products.containsKey(id);
    }

    /**
     * Delete product by ID
     */
    public void deleteById(String id) {
        products.remove(id);
    }

    /**
     * Get total count of products
     */
    public int count() {
        return products.size();
    }

    /**
     * Clear all products
     */
    public void clear() {
        products.clear();
    }
}
