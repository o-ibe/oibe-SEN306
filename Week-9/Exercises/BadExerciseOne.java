class RoomService {
    boolean isAvailable(String type) { return true; }
    void book(String type, String guest) { System.out.println("Room booked!"); }
}

class PaymentService {
    boolean charge(String guest, double amount) { return true; }
}

class LoyaltyPoints {
    void addPoints(String guest, int points) { System.out.println("Points added!"); }
}

class EmailService {
    void sendConfirmation(String guest, String type) { System.out.println("Email sent!"); }
}

public class BadExerciseOne {
    public static void main(String[] args) {
        RoomService rooms = new RoomService();
        PaymentService payment = new PaymentService();
        LoyaltyPoints loyalty = new LoyaltyPoints();
        EmailService email = new EmailService();

        String guest = "john@example.com";
        String roomType = "DELUXE";
        double price = 250.00;

        if (rooms.isAvailable(roomType)) {
            if (payment.charge(guest, price)) {
                rooms.book(roomType, guest);
                loyalty.addPoints(guest, (int)price);
                email.sendConfirmation(guest, roomType);
                System.out.println("Booking confirmed");
            } else {
                System.out.println("Payment declined");
            }
        } else {
            System.out.println("Room not available");
        }
    }
}

/* 
 * Reasons why This Code Needs a Facade
 * 1. Tight Coupling: The client knows too many subsystem classes, making it brittle if any of those classes change.
 * 
 * 2. Complex Client Code: The logic involves nested conditionals and manual 
 *    orchestration of multiple objects, which is difficult to read and manage.
 * 
 * 3. Low Reusability: This booking logic is trapped in the Main method; it cannot 
 *    be easily reused elsewhere in the application without duplicating code.
 */