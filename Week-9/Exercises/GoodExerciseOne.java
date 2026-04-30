class RoomService {
    boolean isAvailable(String type) { return true; }
    void book(String type, String guest) { System.out.println("Room " + type + " booked for " + guest); }
}

class PaymentService {
    boolean charge(String guest, double amount) { return true; }
}

class LoyaltyPoints {
    void addPoints(String guest, int points) { System.out.println("Added " + points + " points to " + guest); }
}

class EmailService {
    void sendConfirmation(String guest, String type) { System.out.println("Confirmation sent to " + guest); }
}

class BookingFacade {
    private RoomService rooms;
    private PaymentService payment;
    private LoyaltyPoints loyalty;
    private EmailService email;

    public BookingFacade() {
        this.rooms = new RoomService();
        this.payment = new PaymentService();
        this.loyalty = new LoyaltyPoints();
        this.email = new EmailService();
    }

    public boolean bookRoom(String guest, String roomType, double price) {
        if (!rooms.isAvailable(roomType)) return false;
        if (!payment.charge(guest, price)) return false;

        rooms.book(roomType, guest);
        loyalty.addPoints(guest, (int)price);
        email.sendConfirmation(guest, roomType);
        return true;
    }
}

public class GoodExerciseOne {
    public static void main(String[] args) {
        BookingFacade booking = new BookingFacade();
        boolean success = booking.bookRoom("john@example.com", "DELUXE", 250.00);
        
        if (success) {
            System.out.println("Booking process finished successfully!");
        }
    }
}