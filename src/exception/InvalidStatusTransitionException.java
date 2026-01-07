package exception;

import enums.OrderStatus;

/**
 * Exception thrown when an invalid order status transition is attempted
 */
public class InvalidStatusTransitionException extends RuntimeException {
    private OrderStatus currentStatus;
    private OrderStatus attemptedStatus;

    public InvalidStatusTransitionException(OrderStatus currentStatus, OrderStatus attemptedStatus) {
        super(String.format("Cannot transition from %s to %s", 
            currentStatus.getDisplayName(), attemptedStatus.getDisplayName()));
        this.currentStatus = currentStatus;
        this.attemptedStatus = attemptedStatus;
    }

    public OrderStatus getCurrentStatus() {
        return currentStatus;
    }

    public OrderStatus getAttemptedStatus() {
        return attemptedStatus;
    }
}
