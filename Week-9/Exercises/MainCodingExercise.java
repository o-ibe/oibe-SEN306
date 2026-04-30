class Inventory {
    boolean checkStock(String productId) { return true; }
    void reserve(String productId) { System.out.println("Inventory: Reserved " + productId); }
    void release(String productId) { System.out.println("Inventory: Released " + productId); }
}

class Payment {
    boolean charge(String userId, double amount) { 
        System.out.println("Payment: Charged $" + amount + " to " + userId);
        return true; 
    }
    void refund(String userId, double amount) { System.out.println("Payment: Refunded $" + amount); }
}

class Shipping {
    String createLabel(String address) { return "TRK" + System.currentTimeMillis(); }
    void schedulePickup(String label) { System.out.println("Shipping: Pickup scheduled for " + label); }
    // Used to simulate a failure for the rollback demo
    boolean isAvailable() { return true; } 
}

class Email {
    void send(String to, String subject, String body) { System.out.println("Email: Sent to " + to); }
}

class OrderResult {
    private final boolean success;
    private final String trackingNumber;
    private final String message;

    public OrderResult(boolean success, String trackingNumber, String message) {
        this.success = success;
        this.trackingNumber = trackingNumber;
        this.message = message;
    }

    @Override
    public String toString() {
        return "Result [Success=" + success + ", Tracking=" + trackingNumber + ", Message=" + message + "]";
    }
}

class CheckoutFacade {
    private Inventory inventory;
    private Payment payment;
    private Shipping shipping;
    private Email email;

    public CheckoutFacade() {
        this.inventory = new Inventory();
        this.payment = new Payment();
        this.shipping = new Shipping();
        this.email = new Email();
    }

    public OrderResult checkout(String userId, String productId, double price, String address) {
        if (!inventory.checkStock(productId)) {
            return new OrderResult(false, null, "Product out of stock");
        }

        if (!payment.charge(userId, price)) {
            return new OrderResult(false, null, "Payment failed");
        }

        inventory.reserve(productId);

        if (!shipping.isAvailable()) {
            payment.refund(userId, price);
            inventory.release(productId);
            return new OrderResult(false, null, "Shipping unavailable. Payment refunded.");
        }

        String label = shipping.createLabel(address);
        shipping.schedulePickup(label);

        email.send(userId, "Order Confirmed", "Your tracking number is: " + label);

        return new OrderResult(true, label, "Order placed successfully!");
    }
}

public class MainCodingExercise {
    public static void main(String[] args) {
        CheckoutFacade checkoutSystem = new CheckoutFacade();
        
        System.out.println("--- Starting Checkout Process ---");
        OrderResult result = checkoutSystem.checkout("omy@pau.edu.ng", "MACBOOK_PRO", 1500.00, "Ibeju-Lekki, Lagos");
        
        System.out.println("\nFinal Status: " + result);
    }
}