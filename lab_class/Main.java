class BankAccount {
    public  double balance = 1000.0;

    // A private helper method
    private void logTransaction() {
        System.out.println("Transaction logged securely.");
    }

    // A public method that calls the private method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            logTransaction(); // Allowed: called from inside the class
        }
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        
        // This works because deposit() is public
        account.deposit(500.0); 
        System.out.println(account.balance);

        // COMPILE ERROR: logTransaction() has private access!
        // account.logTransaction(); 
    }
}