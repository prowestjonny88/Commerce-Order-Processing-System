package service;

import model.Order;
import model.Payment;
import util.ConsoleHelper;
import util.IdGenerator;

/**
 * Service for payment operations (simulated)
 */
public class PaymentService {

    /**
     * Process payment for an order (simulated)
     * @return a successful Payment object
     */
    public Payment processPayment(Order order) {
        String paymentId = IdGenerator.generatePaymentId();
        Payment payment = new Payment(
            paymentId,
            order.getId(),
            order.getTotal(),
            order.getPaymentMethod()
        );

        // Simulate successful payment
        String transactionRef = IdGenerator.generateTransactionReference();
        payment.markSuccessful(transactionRef);

        ConsoleHelper.printInfo(String.format("Payment processed for order %s", order.getId()));
        ConsoleHelper.printInfo(String.format("  Payment ID: %s", paymentId));
        ConsoleHelper.printInfo(String.format("  Transaction Ref: %s", transactionRef));

        return payment;
    }
}
