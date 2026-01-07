package util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Utility class for generating unique IDs
 */
public class IdGenerator {
    private static final AtomicInteger orderCounter = new AtomicInteger(0);
    private static final AtomicInteger paymentCounter = new AtomicInteger(0);

    /**
     * Generate unique order ID (e.g., ORD-001, ORD-002)
     */
    public static String generateOrderId() {
        return String.format("ORD-%03d", orderCounter.incrementAndGet());
    }

    /**
     * Generate unique payment ID (e.g., PAY-001, PAY-002)
     */
    public static String generatePaymentId() {
        return String.format("PAY-%03d", paymentCounter.incrementAndGet());
    }

    /**
     * Generate transaction reference (simulated)
     */
    public static String generateTransactionReference() {
        return "TXN-" + System.currentTimeMillis();
    }

    /**
     * Reset counters (for testing)
     */
    public static void resetCounters() {
        orderCounter.set(0);
        paymentCounter.set(0);
    }
}
