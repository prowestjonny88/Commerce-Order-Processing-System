package repository;

import model.Order;

import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory repository for Order entities
 */
public class OrderRepository {
    private Map<String, Order> orders = new HashMap<>();

    /**
     * Save an order
     */
    public void save(Order order) {
        orders.put(order.getId(), order);
    }

    /**
     * Find order by ID
     */
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(orders.get(id));
    }

    /**
     * Find all orders
     */
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    /**
     * Find orders by customer ID
     */
    public List<Order> findByCustomerId(String customerId) {
        return orders.values().stream()
            .filter(o -> o.getCustomerId().equals(customerId))
            .collect(Collectors.toList());
    }

    /**
     * Check if order exists
     */
    public boolean existsById(String id) {
        return orders.containsKey(id);
    }

    /**
     * Delete order by ID
     */
    public void deleteById(String id) {
        orders.remove(id);
    }

    /**
     * Get total count of orders
     */
    public int count() {
        return orders.size();
    }

    /**
     * Clear all orders
     */
    public void clear() {
        orders.clear();
    }
}
