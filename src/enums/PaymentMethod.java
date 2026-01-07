package enums;

/**
 * Payment method enumeration
 */
public enum PaymentMethod {
    CASH("Cash", "Pay with cash on delivery"),
    CREDIT_CARD("Credit Card", "Pay with credit card"),
    DEBIT_CARD("Debit Card", "Pay with debit card");

    private final String displayName;
    private final String description;

    PaymentMethod(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Get PaymentMethod from integer choice
     */
    public static PaymentMethod fromChoice(int choice) {
        return switch (choice) {
            case 1 -> CASH;
            case 2 -> CREDIT_CARD;
            case 3 -> DEBIT_CARD;
            default -> CASH;
        };
    }
}
