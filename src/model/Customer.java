package model;

import java.time.LocalDateTime;

/**
 * Customer entity representing a buyer in the system
 */
public class Customer {
    private String id;
    private String name;
    private String email;
    private LocalDateTime createdAt;

    public Customer(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.createdAt = LocalDateTime.now();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("Customer[id=%s, name=%s, email=%s]", id, name, email);
    }
}
