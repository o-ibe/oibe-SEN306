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
            System.out.println("Out of stock");
            return;
        }

        if (!pay.charge(customerEmail, amount)) {
            System.out.println("Payment fail");
            return;
        }

        inv.reserve(itemCode);
        String label = ship.createLabel(deliveryAddress);
        ship.schedulePickup(label);
        email.send(customerEmail, "Order", "Shipped");
        System.out.println("Order complete");
    }
}

class Inventory { 
    boolean checkStock(String id) { return true; } 
    void reserve(String id) { System.out.println("Inventory Reserved"); }
}
class Payment { 
    boolean charge(String user, double amt) { return true; } 
}
class Shipping { 
    String createLabel(String addr) { return "LGCY123"; } 
    void schedulePickup(String lbl) { System.out.println("Pickup Scheduled"); }
}
class Email { 
    void send(String to, String sub, String body) { System.out.println("Email Sent"); } 
}

public class BadExerciseThree {
    public static void main(String[] args) {
        LegacyOrderProcessor legacy = new LegacyOrderProcessor();
        
        legacy.processOrder("omy@pau.edu.ng", "LAPTOP-001", 1200.00, "PAU Campus");
    }
}