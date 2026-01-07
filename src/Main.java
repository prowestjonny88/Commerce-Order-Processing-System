import model.*;
import service.*;
import repository.*;
import util.ConsoleHelper;

import java.util.Scanner;

/**
 * Commerce Order Processing System
 * Main entry point with console menu
 */
public class Main {
    
    private static Scanner scanner = new Scanner(System.in);
    private static ProductService productService;
    private static CartService cartService;
    private static OrderService orderService;
    private static InventoryService inventoryService;
    private static PaymentService paymentService;
    private static ShoppingCart currentCart;
    private static Customer currentCustomer;

    public static void main(String[] args) {
        initializeServices();
        initializeSampleData();
        
        System.out.println("\n" + ConsoleHelper.WELCOME_BANNER);
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = ConsoleHelper.readInt(scanner, "Enter choice: ");
            
            switch (choice) {
                case 1 -> viewProducts();
                case 2 -> searchProduct();
                case 3 -> addToCart();
                case 4 -> viewCart();
                case 5 -> updateCartItem();
                case 6 -> removeFromCart();
                case 7 -> checkout();
                case 8 -> viewOrders();
                case 9 -> viewOrderDetails();
                case 10 -> updateOrderStatus();
                case 11 -> cancelOrder();
                case 12 -> viewInventory();
                case 0 -> {
                    running = false;
                    System.out.println("\nThank you for using Commerce Order Processing System!");
                }
                default -> System.out.println("\n[ERROR] Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void initializeServices() {
        ProductRepository productRepo = new ProductRepository();
        OrderRepository orderRepo = new OrderRepository();
        CustomerRepository customerRepo = new CustomerRepository();
        
        productService = new ProductService(productRepo);
        inventoryService = new InventoryService(productRepo);
        cartService = new CartService(inventoryService);
        paymentService = new PaymentService();
        orderService = new OrderService(orderRepo, inventoryService, paymentService);
    }

    private static void initializeSampleData() {
        productService.initializeSampleProducts();
        currentCustomer = new Customer("CUST-001", "John Doe", "john@example.com");
        currentCart = new ShoppingCart(currentCustomer.getId());
    }

    private static void displayMenu() {
        System.out.println("\n" + ConsoleHelper.MENU);
    }

    private static void viewProducts() {
        System.out.println("\n=== ALL PRODUCTS ===");
        productService.displayAllProducts();
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void searchProduct() {
        System.out.println("\n=== SEARCH PRODUCT ===");
        String keyword = ConsoleHelper.readString(scanner, "Enter product ID or name: ");
        productService.searchProduct(keyword);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void addToCart() {
        System.out.println("\n=== ADD TO CART ===");
        String productId = ConsoleHelper.readString(scanner, "Enter Product ID: ");
        int quantity = ConsoleHelper.readInt(scanner, "Enter quantity: ");
        cartService.addItem(currentCart, productId, quantity, productService);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void viewCart() {
        System.out.println("\n=== YOUR CART ===");
        cartService.displayCart(currentCart);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void updateCartItem() {
        System.out.println("\n=== UPDATE CART ITEM ===");
        String productId = ConsoleHelper.readString(scanner, "Enter Product ID to update: ");
        int newQuantity = ConsoleHelper.readInt(scanner, "Enter new quantity (0 to remove): ");
        cartService.updateQuantity(currentCart, productId, newQuantity);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void removeFromCart() {
        System.out.println("\n=== REMOVE FROM CART ===");
        String productId = ConsoleHelper.readString(scanner, "Enter Product ID to remove: ");
        cartService.removeItem(currentCart, productId);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void checkout() {
        System.out.println("\n=== CHECKOUT ===");
        if (currentCart.isEmpty()) {
            ConsoleHelper.printError("Cart is empty!");
            ConsoleHelper.pressEnterToContinue(scanner);
            return;
        }
        
        System.out.println("Select payment method:");
        System.out.println("1. CASH");
        System.out.println("2. CREDIT_CARD");
        System.out.println("3. DEBIT_CARD");
        int paymentChoice = ConsoleHelper.readInt(scanner, "Choice: ");
        
        Order order = orderService.createOrder(currentCart, currentCustomer, paymentChoice);
        if (order != null) {
            currentCart = new ShoppingCart(currentCustomer.getId()); // Reset cart
        }
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void viewOrders() {
        System.out.println("\n=== ALL ORDERS ===");
        orderService.displayAllOrders();
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void viewOrderDetails() {
        System.out.println("\n=== ORDER DETAILS ===");
        String orderId = ConsoleHelper.readString(scanner, "Enter Order ID: ");
        orderService.displayOrderDetails(orderId);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void updateOrderStatus() {
        System.out.println("\n=== UPDATE ORDER STATUS ===");
        String orderId = ConsoleHelper.readString(scanner, "Enter Order ID: ");
        System.out.println("Select new status:");
        System.out.println("1. CONFIRMED");
        System.out.println("2. SHIPPED");
        System.out.println("3. DELIVERED");
        int statusChoice = ConsoleHelper.readInt(scanner, "Choice: ");
        orderService.updateOrderStatus(orderId, statusChoice);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void cancelOrder() {
        System.out.println("\n=== CANCEL ORDER ===");
        String orderId = ConsoleHelper.readString(scanner, "Enter Order ID to cancel: ");
        orderService.cancelOrder(orderId);
        ConsoleHelper.pressEnterToContinue(scanner);
    }

    private static void viewInventory() {
        System.out.println("\n=== INVENTORY STATUS ===");
        inventoryService.displayInventory(productService);
        ConsoleHelper.pressEnterToContinue(scanner);
    }
}
