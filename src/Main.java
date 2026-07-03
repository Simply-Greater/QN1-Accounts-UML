public class Main {
    public static void main(String[] args) {
        System.out.println("=== COMMUNITY BANK ACCOUNT SYSTEM ===\n");

        Customer customer = new Customer("John Doe");

        SavingsAccount savings = new SavingsAccount("SAV001", 1000.0, 5.0);
        CurrentAccount current = new CurrentAccount("CUR001", 500.0, 200.0);

        customer.addAccount(savings);
        customer.addAccount(current);

        savings.deposit(300);
        savings.addInterest();

        current.withdraw(650);

        System.out.println("Customer: " + customer.getName());   // Fixed here
        System.out.println("Total Worth: $" + String.format("%.2f", customer.totalWorth()));
        System.out.println("\n" + savings.generateStatement());
        System.out.println("\n" + current.generateStatement());

        System.out.println("\n=== PROGRAM RUN SUCCESSFULLY ===");
    }
}