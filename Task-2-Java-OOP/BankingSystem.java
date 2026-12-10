
import java.util.Scanner;

// Abstraction
abstract class BankAccount {

    // Encapsulation
    private String accountHolder;
    private double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Getters
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Setter
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    abstract void calculateInterest();

    public void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

// Inheritance
class SavingsAccount extends BankAccount {

    SavingsAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    // Polymorphism: method overriding
    @Override
    void calculateInterest() {
        double interest = getBalance() * 0.05;
        System.out.println("Savings Interest: " + interest);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}

// Another child class
class CurrentAccount extends BankAccount {

    CurrentAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    // Polymorphism: method overriding
    @Override
    void calculateInterest() {
        System.out.println("Current Account: No interest provided.");
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        SavingsAccount account =
                new SavingsAccount("Rahul", 10000);

        System.out.println("===== Banking System =====");

        account.displayDetails();

        System.out.print("Enter deposit amount: ");
        double depositAmount = scanner.nextDouble();

        account.deposit(depositAmount);

        System.out.print("Enter withdrawal amount: ");
        double withdrawalAmount = scanner.nextDouble();

        account.withdraw(withdrawalAmount);

        System.out.println("\n===== Final Account Details =====");

        account.displayDetails();

        account.calculateInterest();

        // Demonstrating polymorphism
        BankAccount currentAccount =
                new CurrentAccount("Priya", 20000);

        currentAccount.displayDetails();
        currentAccount.calculateInterest();

        scanner.close();
    }
}
