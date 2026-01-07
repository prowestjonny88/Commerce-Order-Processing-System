package model;

import enums.PaymentMethod;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Payment entity representing a payment transaction
 */
public class Payment {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String id;
    private String orderId;
    private double amount;
    private PaymentMethod method;
    private boolean successful;
    private String transactionReference;
    private LocalDateTime processedAt;

    public Payment(String id, String orderId, double amount, PaymentMethod method) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
        this.method = method;
        this.successful = false;
        this.transactionReference = null;
        this.processedAt = null;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }

    /**
     * Mark payment as successful
     */
    public void markSuccessful(String transactionReference) {
        this.successful = true;
        this.transactionReference = transactionReference;
        this.processedAt = LocalDateTime.now();
    }

    /**
     * Mark payment as failed
     */
    public void markFailed() {
        this.successful = false;
        this.processedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Payment ID: %s\n", id));
        sb.append(String.format("Order ID: %s\n", orderId));
        sb.append(String.format("Amount: $%.2f\n", amount));
        sb.append(String.format("Method: %s\n", method.getDisplayName()));
        sb.append(String.format("Status: %s\n", successful ? "SUCCESS" : "PENDING/FAILED"));
        if (transactionReference != null) {
            sb.append(String.format("Transaction Ref: %s\n", transactionReference));
        }
        if (processedAt != null) {
            sb.append(String.format("Processed At: %s\n", processedAt.format(DATE_FORMAT)));
        }
        return sb.toString();
    }
}
