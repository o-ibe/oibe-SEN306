// DO NOT MODIFY THIS CLASS
class LegacyOrderProcessor {
    public void processOrder(String customerEmail, String itemCode, 
                            double amount, String deliveryAddress) {
        // Hardcoded dependencies inside 
        Inventory inv = new Inventory();
        Payment pay = new Payment();
        Shipping ship = new Shipping();
        Email email = new Email();

        if (!inv.checkStock(itemCode)) {
            System.out.println("Legacy System: Out of stock");
            return;
        }
        if (!pay.charge(customerEmail, amount)) {
            System.out.println("Legacy System: Payment failed");
            return;
        }
        inv.reserve(itemCode);
        String label = ship.createLabel(deliveryAddress);
        ship.schedulePickup(label);
        email.send(customerEmail, "Order Update", "Your item " + itemCode + " is shipped.");
        System.out.println("Legacy System: Order complete!");
    }
}

class Inventory { 
    boolean checkStock(String id) { return true; } 
    void reserve(String id) { System.out.println("Inventory: Item reserved."); }
}
class Payment { 
    boolean charge(String user, double amt) { return true; } 
}
class Shipping { 
    String createLabel(String addr) { return "LGCY-TRACK-99"; } 
    void schedulePickup(String lbl) { System.out.println("Shipping: Pickup scheduled."); }
}
class Email { 
    void send(String to, String sub, String body) { System.out.println("Email: Confirmation sent to " + to); } 
}

// Uses composition by holding an instance of the Legacy class
class LegacyOrderFacade {
    private LegacyOrderProcessor legacyProcessor;

    public LegacyOrderFacade() {
        this.legacyProcessor = new LegacyOrderProcessor();
    }

    public void placeOrder(String email, String item, double price, String address) {
        System.out.println(">>> Facade: Directing request to Legacy System...");
        legacyProcessor.processOrder(email, item, price, address);
    }
}

public class GoodExerciseThree {
    public static void main(String[] args) {
        LegacyOrderFacade facade = new LegacyOrderFacade();
        
        facade.placeOrder("omy@pau.edu.ng", "SAMSUNG_S24", 850.00, "PAU Main Campus");
    }
}