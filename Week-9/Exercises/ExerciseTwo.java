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
    void schedulePickup(String label) { System.out.println("Shipping: Pickup scheduled"); }
    boolean isAvailable() { return true; } 
}

class Email {
    void send(String to, String subject, String body) { System.out.println("Email: Sent to " + to + "\nContent: " + body); }
}

class TaxCalculator {
    public double calculateTax(double price, String state) {
        double rate = state.equalsIgnoreCase("CA") ? 0.08 : 0.0;
        return price * rate;
    }
}

class Logger {
    public void log(String userId, String status) {
        // Log every checkout attempt with a timestamp
        System.out.println("[LOG " + System.currentTimeMillis() + "] User: " + userId + " | Status: " + status);
    }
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
    private TaxCalculator taxCalculator;
    private Logger logger;               

    public CheckoutFacade() {
        this.inventory = new Inventory();
        this.payment = new Payment();
        this.shipping = new Shipping();
        this.email = new Email();
        this.taxCalculator = new TaxCalculator(); 
        this.logger = new Logger();               
    }

    public OrderResult checkout(String userId, String productId, double price, String address, String state) {
        double tax = taxCalculator.calculateTax(price, state);
        double total = price + tax;

        logger.log(userId, "Attempting checkout for " + productId);

        if (!inventory.checkStock(productId)) {
            logger.log(userId, "Failed: Out of stock");
            return new OrderResult(false, null, "Out of stock");
        }

        if (!payment.charge(userId, total)) {
            logger.log(userId, "Failed: Payment declined");
            return new OrderResult(false, null, "Payment failed");
        }

        inventory.reserve(productId);

        if (!shipping.isAvailable()) {
            payment.refund(userId, total);
            inventory.release(productId);
            logger.log(userId, "Failed: Shipping unavailable");
            return new OrderResult(false, null, "Shipping failed");
        }

        String label = shipping.createLabel(address);
        shipping.schedulePickup(label);

        email.send(userId, "Order Confirmed", 
            "Total Price (incl. tax): $" + total + "\nTracking: " + label);

        logger.log(userId, "Success: Order " + label);
        return new OrderResult(true, label, "Success");
    }
}

public class ExerciseTwo {
    public static void main(String[] args) {
        CheckoutFacade checkoutSystem = new CheckoutFacade();
        
        // Added a 'state' parameter to satisfy the Tax requirement
        checkoutSystem.checkout("omy@pau.edu.ng", "IPHONE_15", 1000.00, "123 Silicon Valley", "CA");
    }
}