// CurrentAccount.java
public class CurrentAccount extends Account {

    private double overdraft;   // Private attribute as shown in UML

    // Constructor
    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    // Withdraw method - can go into overdraft up to the limit
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= -overdraft) {
            balance -= amount;
            return true;
        }
        return false;   // Withdrawal failed (exceeds overdraft limit)
    }
}
