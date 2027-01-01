class BankAccount {

    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String name, double amount) {
        accountHolder = name;

        if (amount >= 0) {
            balance = amount;
        } else {
            balance = 0;
        }
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Setter
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Balance cannot be negative!");
        }
    }

    // Display method
    public void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

// Main class
public class exp3 {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Vyshnavi", 5000);

        System.out.println("Initial Account Details:");
        account.display();

        System.out.println("\nTesting negative balance:");
        account.setBalance(-1000);

        System.out.println("Current Balance: " + account.getBalance());

        System.out.println("\nTesting valid balance:");
        account.setBalance(7000);

        System.out.println("Updated Balance: " + account.getBalance());

        System.out.println("\nTesting zero balance:");
        account.setBalance(0);

        System.out.println("Final Balance: " + account.getBalance());
    }
}