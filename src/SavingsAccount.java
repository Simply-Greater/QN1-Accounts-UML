// SavingsAccount.java
public class SavingsAccount extends Account {

    private double rate;   // Private attribute as shown in UML

    // Constructor
    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    // Withdraw method - cannot go below zero
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance - amount >= 0) {
            balance -= amount;
            return true;
        }
        return false;   // Withdrawal failed
    }

    // Adds interest to the account
    public void addInterest() {
        balance += balance * (rate / 100.0);
    }
}