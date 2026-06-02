import java.util.HashMap;

// Mock structures to match the slides and let the file compile
class DataStore { 
    String lastOrderTimestamp = "None"; 
    int activeOrders = 0; 
}

class StatusMap extends HashMap<String, String> {}

public class ProjectBefore {

    public void processCustomer(String name, String email, int age, String orderType, 
                                int quantity, double price, DataStore d, StatusMap status, String country) {
        
        double totalCost = quantity * price;
        
        if (country.equals("CA")) {
            totalCost += totalCost * 0.05; 
        }
        
        d.lastOrderTimestamp = "2026-06-02";
        d.activeOrders += 1;
        
        if (orderType.equals("PREMIUM")) {
            status.put("level", "VIP");
            System.out.println("Processing premium dispatch for " + name + " (" + email + ")");
        } else {
            status.put("level", "STANDARD");
            System.out.println("Processing regular dispatch for " + name);
        }
        
        System.out.println("Billed total: $" + totalCost);
    }

    public static void main(String[] args) {
        ProjectBefore project = new ProjectBefore();

        DataStore store = new DataStore();
        StatusMap status = new StatusMap();

        System.out.println("--- Running Project BEFORE Refactoring ---");
        System.out.println("Initial Tracker - Active Orders: " + store.activeOrders);

        project.processCustomer("Omyinyechukwu", "omyinye@email.com", 21, "PREMIUM", 3, 150.0, store, status, "CA");

        System.out.println("Post-Routine Tracker - Active Orders: " + store.activeOrders);
        System.out.println("Post-Routine Tracker - Timestamp: " + store.lastOrderTimestamp);
    }
}