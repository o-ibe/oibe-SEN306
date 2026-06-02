import java.time.LocalDate;
import java.util.HashMap;

class Customer {
    String name;
    String email;
    int age;
    String country;

    public Customer(String name, String email, int age, String country) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.country = country;
    }
}

// Reuse mock helper classes for tracking
class CleanDataStore { 
    String lastOrderTimestamp = "None"; 
    int activeOrders = 0; 
}
class CleanStatusMap extends HashMap<String, String> {}

public class ProjectAfter {
    private static final double CA_TAX_RATE = 0.05;

    private void validateOrderDetails(int quantity, double price, String orderType) {
        if (quantity < 0 || price < 0) {
            throw new IllegalArgumentException("Quantity and price must be non-negative values.");
        }
        if (!"STANDARD".equals(orderType) && !"PREMIUM".equals(orderType)) {
            throw new IllegalArgumentException("Unknown order type tier provided.");
        }
    }

    public double calculateTotalCost(int quantity, double price, String country) {
        double cost = quantity * price;
        if ("CA".equalsIgnoreCase(country)) {
            cost += cost * CA_TAX_RATE;
        }
        return cost;
    }

    public void updateOrderTracking(CleanDataStore d) {
        d.lastOrderTimestamp = LocalDate.now().toString();
        d.activeOrders += 1;
    }

    public void dispatchPackage(Customer customer, String orderType, CleanStatusMap status) {
        if ("PREMIUM".equals(orderType)) {
            status.put("level", "VIP");
            System.out.println("Processing premium dispatch for " + customer.name + " (" + customer.email + ")");
        } else {
            status.put("level", "STANDARD");
            System.out.println("Processing regular dispatch for " + customer.name);
        }
    }

    public double processCustomerOrder(Customer customer, String orderType, int quantity, double price, 
                                       CleanDataStore d, CleanStatusMap status) {
        validateOrderDetails(quantity, price, orderType);
        
        double finalBill = calculateTotalCost(quantity, price, customer.country);
        updateOrderTracking(d);
        dispatchPackage(customer, orderType, status);
        
        System.out.println("Billed total: $" + finalBill);
        return finalBill;
    }

    public static void main(String[] args) {
        ProjectAfter engine = new ProjectAfter();

        Customer customerObj = new Customer("Omyinyechukwu", "omyinye@email.com", 21, "CA");

        CleanDataStore trackingStore = new CleanDataStore();
        CleanStatusMap customerStatus = new CleanStatusMap();

        System.out.println("--- Running Project AFTER Refactoring ---");
        
        engine.processCustomerOrder(customerObj, "PREMIUM", 3, 150.0, trackingStore, customerStatus);

        System.out.println("Post-Routine Refactored Orders: " + trackingStore.activeOrders);
    }
}