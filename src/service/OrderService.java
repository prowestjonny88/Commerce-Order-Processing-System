package service;

import enums.OrderStatus;
import enums.PaymentMethod;
import exception.InvalidStatusTransitionException;
import exception.OrderNotFoundException;
import model.*;
import repository.OrderRepository;
import util.ConsoleHelper;
import util.IdGenerator;

import java.util.List;

/**
 * Service for order operations
 */
public class OrderService {
    private OrderRepository orderRepository;
    private InventoryService inventoryService;
    private PaymentService paymentService;

    public OrderService(OrderRepository orderRepository, InventoryService inventoryService, 
                       PaymentService paymentService) {
        this.orderRepository = orderRepository;
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
    }

    /**
     * Create order from shopping cart
     */
    public Order createOrder(ShoppingCart cart, Customer customer, int paymentChoice) {
        if (cart.isEmpty()) {
            ConsoleHelper.printError("Cannot create order from empty cart");
            return null;
        }

        // Validate stock for all items
        for (CartItem item : cart.getItems()) {
            if (!inventoryService.checkStock(item.getProductId(), item.getQuantity())) {
                ConsoleHelper.printError("Insufficient stock for: " + item.getProductName());
                return null;
            }
        }

        // Create order
        PaymentMethod paymentMethod = PaymentMethod.fromChoice(paymentChoice);
        String orderId = IdGenerator.generateOrderId();
        Order order = new Order(orderId, customer.getId(), cart.getItems(), paymentMethod);

        // Process payment (simulated - always succeeds)
        Payment payment = paymentService.processPayment(order);
        order.setPaymentId(payment.getId());

        // Deduct inventory
        for (CartItem item : cart.getItems()) {
            inventoryService.deductStock(item.getProductId(), item.getQuantity());
        }

        // Save order
        orderRepository.save(order);

        ConsoleHelper.printSuccess("Order created successfully!");
        System.out.println(order.toString());

        return order;
    }

    /**
     * Get order by ID
     */
    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId.toUpperCase())
            .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    /**
     * Get all orders
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    /**
     * Display all orders
     */
    public void displayAllOrders() {
        List<Order> orders = orderRepository.findAll();
        
        if (orders.isEmpty()) {
            ConsoleHelper.printInfo("No orders found.");
            return;
        }

        ConsoleHelper.printOrderListHeader();
        orders.forEach(o -> System.out.println(o.toSummaryString()));
        ConsoleHelper.printOrderListFooter();
        System.out.println("Total: " + orders.size() + " order(s)");
    }

    /**
     * Display order details
     */
    public void displayOrderDetails(String orderId) {
        try {
            Order order = getOrderById(orderId);
            System.out.println(order.toString());
        } catch (OrderNotFoundException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    /**
     * Update order status
     */
    public void updateOrderStatus(String orderId, int statusChoice) {
        try {
            Order order = getOrderById(orderId);
            OrderStatus currentStatus = order.getStatus();
            OrderStatus newStatus = getStatusFromChoice(statusChoice, currentStatus);

            if (newStatus == null) {
                ConsoleHelper.printError("Invalid status choice");
                return;
            }

            if (order.updateStatus(newStatus)) {
                ConsoleHelper.printSuccess(String.format("Order %s status updated: %s → %s",
                    orderId, currentStatus.getDisplayName(), newStatus.getDisplayName()));
            } else {
                throw new InvalidStatusTransitionException(currentStatus, newStatus);
            }
        } catch (OrderNotFoundException e) {
            ConsoleHelper.printError(e.getMessage());
        } catch (InvalidStatusTransitionException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    /**
     * Cancel order
     */
    public void cancelOrder(String orderId) {
        try {
            Order order = getOrderById(orderId);

            if (!order.canCancel()) {
                ConsoleHelper.printError(String.format(
                    "Cannot cancel order in %s status. Only PENDING or CONFIRMED orders can be cancelled.",
                    order.getStatus().getDisplayName()));
                return;
            }

            // Restore inventory
            for (OrderItem item : order.getItems()) {
                inventoryService.restoreStock(item.getProductId(), item.getQuantity());
            }

            // Cancel order
            order.cancel();
            ConsoleHelper.printSuccess("Order " + orderId + " has been cancelled.");
            ConsoleHelper.printInfo("Inventory has been restored.");

        } catch (OrderNotFoundException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    /**
     * Get OrderStatus from menu choice
     */
    private OrderStatus getStatusFromChoice(int choice, OrderStatus currentStatus) {
        return switch (choice) {
            case 1 -> OrderStatus.CONFIRMED;
            case 2 -> OrderStatus.SHIPPED;
            case 3 -> OrderStatus.DELIVERED;
            default -> null;
        };
    }
}
