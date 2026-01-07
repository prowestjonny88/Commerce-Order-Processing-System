package util;

import java.util.Scanner;

/**
 * Utility class for console I/O operations
 */
public class ConsoleHelper {

    public static final String WELCOME_BANNER = """
+--------------------------------------------------------------------+
|                                                                    |
|            COMMERCE ORDER PROCESSING SYSTEM                        |
|                                                                    |
|                         Welcome!                                   |
|                                                                    |
+--------------------------------------------------------------------+
""";

    public static final String MENU = """
+--------------------------------------------------------------------+
|                            MAIN MENU                               |
+--------------------------------------------------------------------+
|  1. View Products              7. Checkout (Create Order)          |
|  2. Search Product             8. View Orders                      |
|  3. Add to Cart                9. View Order Details               |
|  4. View Cart                  10. Update Order Status             |
|  5. Update Cart Item           11. Cancel Order                    |
|  6. Remove from Cart           12. View Inventory                  |
|                                                                    |
|  0. Exit                                                           |
+--------------------------------------------------------------------+
""";

    /**
     * Read an integer from console with prompt
     */
    public static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("[ERROR] Please enter a valid number.");
            scanner.next(); // consume invalid input
            System.out.print(prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    /**
     * Read a string from console with prompt
     */
    public static String readString(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Read a double from console with prompt
     */
    public static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.println("[ERROR] Please enter a valid number.");
            scanner.next(); // consume invalid input
            System.out.print(prompt);
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return value;
    }

    /**
     * Print a success message
     */
    public static void printSuccess(String message) {
        System.out.println("[SUCCESS] " + message);
    }

    /**
     * Print an error message
     */
    public static void printError(String message) {
        System.out.println("[ERROR] " + message);
    }

    /**
     * Print an info message
     */
    public static void printInfo(String message) {
        System.out.println("[INFO] " + message);
    }

    /**
     * Print a separator line
     */
    public static void printSeparator() {
        System.out.println("-".repeat(70));
    }

    /**
     * Print table header for products
     */
    public static void printProductHeader() {
        System.out.println("-".repeat(55));
        System.out.printf("| %-8s | %-20s | %9s | %5s |\n", "ID", "Name", "Price", "Stock");
        System.out.println("-".repeat(55));
    }

    /**
     * Print table footer for products
     */
    public static void printProductFooter() {
        System.out.println("-".repeat(55));
    }

    /**
     * Print table header for orders
     */
    public static void printOrderListHeader() {
        System.out.println("-".repeat(80));
        System.out.printf("| %-10s | %-10s | %-12s | %10s | %-19s |\n", 
            "Order ID", "Customer", "Status", "Total", "Created");
        System.out.println("-".repeat(80));
    }

    /**
     * Print table footer for orders
     */
    public static void printOrderListFooter() {
        System.out.println("-".repeat(80));
    }

    /**
     * Pause and wait for user to press Enter
     */
    public static void pressEnterToContinue(Scanner scanner) {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
