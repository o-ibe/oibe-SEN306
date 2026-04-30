public class BadExample {
    public static void main(String[] args) {
        // Step 1: Manual setup of every single subsystem
        Inventory inv = new Inventory();
        Shipping ship = new Shipping();
        Payment pay = new Payment();
        Email email = new Email();

        String guest = "alice@example.com";
        String product = "LAPTOP";

        // Step 2: The "Painful" nested logic
        if (inv.checkStock(product)) {
            if (pay.charge(guest, 999.99)) {
                inv.reserve(product);
                String label = ship.createLabel("123 Main St");
                ship.schedulePickup(label);
                email.send(guest, "Order Confirmed", "On its way!");
                System.out.println("Order success!");
            } else {
                System.out.println("Payment failed");
            }
        } else {
            System.out.println("Out of stock");
        }
    }
}