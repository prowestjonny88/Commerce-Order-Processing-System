package repository;

import model.Customer;

import java.util.*;

/**
 * In-memory repository for Customer entities
 */
public class CustomerRepository {
    private Map<String, Customer> customers = new HashMap<>();

    /**
     * Save a customer
     */
    public void save(Customer customer) {
        customers.put(customer.getId(), customer);
    }

    /**
     * Find customer by ID
     */
    public Optional<Customer> findById(String id) {
        return Optional.ofNullable(customers.get(id));
    }

    /**
     * Find customer by email
     */
    public Optional<Customer> findByEmail(String email) {
        return customers.values().stream()
            .filter(c -> c.getEmail().equalsIgnoreCase(email))
            .findFirst();
    }

    /**
     * Find all customers
     */
    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    /**
     * Check if customer exists
     */
    public boolean existsById(String id) {
        return customers.containsKey(id);
    }

    /**
     * Delete customer by ID
     */
    public void deleteById(String id) {
        customers.remove(id);
    }

    /**
     * Get total count of customers
     */
    public int count() {
        return customers.size();
    }

    /**
     * Clear all customers
     */
    public void clear() {
        customers.clear();
    }
}
