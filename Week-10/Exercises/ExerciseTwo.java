// Parent Class
class BankAccount {
    protected double balance; 

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) {
        if (amount <= balance) balance -= amount;
    }
}

// Child Class
class OverdraftAccount extends BankAccount {
    public OverdraftAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        // This direct access to 'balance' is the "Information Hiding" breach
        if (balance - amount >= -500) { 
            balance -= amount;
            System.out.println("Withdrew: " + amount + " | Balance: " + balance);
        }
    }
}

// Main Method
public class ExerciseTwo {
    public static void main(String[] args) {
        OverdraftAccount myAcc = new OverdraftAccount(100);
        myAcc.withdraw(300); 
    }
}