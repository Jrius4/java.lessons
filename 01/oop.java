// This code demonstrates encapsulation in Java by creating a BankAccount class
// that encapsulates the balance field and provides methods to deposit, withdraw, and check the balance.
class BankAccount {
    private double balance; // hide field

    // method to deposit the amount (top up the balance)
    public void deposit(double amount){
        balance += amount; // topping up the balance with new amount
    }

    // method to withdraw the amount (reduce the balance)
    public void withdraw(double amount) {
        if (amount <= balance) { // checking if there are sufficient funds
            balance -= amount; // reducing the balance by the withdrawn amount
        } else {
            System.out.println("Insufficient funds for withdrawal."); // error message
        }
    }
    // method to get the current balance
    public double getBalance() {
        return balance; // returning the current balance
    }


    // main method to test the BankAccount class
    public static void main(String[] args) {
        BankAccount account = new BankAccount(); // initializing creating a new BankAccount object
        account.deposit(1000); // depositing 1000
        System.out.println("Current Balance: " + account.getBalance()); // checking balance

        account.withdraw(500); // withdrawing 500
        System.out.println("Current Balance after withdrawal: " + account.getBalance()); // checking balance

        account.withdraw(600); // trying to withdraw more than the current balance
        System.out.println("Final Balance: " + account.getBalance()); // checking final balance
    }

}