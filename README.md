# Commerce Order Processing System (Java Console Application)

## 1. Overview

This is a simple, console-based e-commerce order processing system built entirely in standard Java. It serves as a practical demonstration of core Object-Oriented Programming (OOP) principles without relying on any external frameworks or databases. The entire application runs in the terminal, managing products, inventory, shopping carts, and orders using in-memory data structures.

## 2. Features

- **Product Management**: View and search for products.
- **Dynamic Shopping Cart**: Add, update, and remove items from a personal cart.
- **Order Creation**: Convert a shopping cart into a formal order (checkout).
- **Order Lifecycle Management**: Track and update order statuses (Pending, Confirmed, Shipped, Delivered, Cancelled).
- **Inventory Control**: Stock levels automatically decrease on order confirmation and are restored if an order is cancelled.
- **In-Memory Data**: All data is stored in memory using Java Collections (HashMap, ArrayList), resetting when the application closes.
- **Interactive Console Menu**: A user-friendly, numbered menu for easy navigation and operation.

## 3. Tech Stack

- **Language**: Java 17+
- **Build Tool**: Standard `javac` (no Maven or Gradle required)
- **Dependencies**: None

## 4. Getting Started

Follow these instructions to compile and run the application on your local machine.

### Prerequisites

- [JDK (Java Development Kit)](https://www.oracle.com/java/technologies/downloads/) version 17 or higher must be installed.
- Your `JAVA_HOME` environment variable should be set up correctly.

### Compilation

1.  **Open a terminal** or command prompt.
2.  **Navigate to the project's root directory**:
    ```sh
    cd path\to\Commerce-Order-Processing-System
    ```
3.  **Compile all the `.java` source files**. This command creates the necessary `.class` files in the `out` directory (which will be created if it doesn't exist).

    **On Windows (cmd):**
    ```cmd
    javac -d out src\*.java src\enums\*.java src\exception\*.java src\model\*.java src\repository\*.java src\service\*.java src\util\*.java
    ```

    **On macOS/Linux (bash):**
    ```bash
    javac -d out src/*.java src/enums/*.java src/exception/*.java src/model/*.java src/repository/*.java src/service/*.java src/util/*.java
    ```

### Running the Application

1.  After a successful compilation, run the application using the following command from the **root directory**:
    ```sh
    java -cp out Main
    ```
2.  The application will start, and you will see the welcome banner and the main menu.

## 5. How to Use

The application is operated through a simple command-line menu. At each step, enter the number corresponding to your desired action and press `Enter`.

### Example Workflow (A Happy Path)

1.  **Run the application**: `java -cp out Main`
2.  **View Products**: Enter `1` to see the list of pre-loaded sample products.
3.  **Add to Cart**: Enter `3`. When prompted, enter a Product ID (e.g., `PROD-001`) and a quantity (e.g., `1`).
4.  **View Cart**: Enter `4` to review the items in your cart and see the calculated total.
5.  **Checkout**: Enter `7`. Choose a payment method to create a new order with `PENDING` status.
6.  **View Orders**: Enter `8` to see a summary of your newly created order.
7.  **Update Order Status**: Enter `10`. Provide the Order ID and select a new status like `CONFIRMED` or `SHIPPED`.
8.  **Exit**: Enter `0` to close the application.

## 6. Project Structure

The project follows a clean, package-based architecture to separate concerns:

```
src/
├── Main.java                # Application entry point and console menu logic
├── enums/                   # Enumerations (OrderStatus, PaymentMethod)
├── exception/               # Custom exception classes for specific errors
├── model/                   # Data models (Product, Order, Customer, etc.)
├── repository/              # In-memory data storage and retrieval (e.g., ProductRepository)
├── service/                 # Business logic for operations (e.g., OrderService)
└── util/                    # Helper classes (ConsoleHelper, IdGenerator)
```

## 7. Presentation Link

https://youtu.be/B9aDynhxJFY  
