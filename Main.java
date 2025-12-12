class BankAccount {

    private String accountNumber;
    private String holderName;
    private double balance;

    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " deposited successfully. New Balance: " + balance);
    }

    String withdraw(double amount) {
        balance -= amount;
        return "Withdrawn: " + amount + " | Available Balance: " + balance;
    }

    double getBalance() {
        return balance;
    }

    void printDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Balance        : " + balance);
    }
}

class SavingsAccount extends BankAccount {

    private double interestRate;

    SavingsAccount(String accNo, String name, double balance, double interestRate) {
        super(accNo, name, balance);
        this.interestRate = interestRate;
    }

    @Override
    String withdraw(double amount) {
        if (amount > getBalance()) {
            return "Withdrawal Failed! Insufficient Balance.";
        }
        return super.withdraw(amount);
    }

    void applyInterest() {
        double interest = getBalance() * (interestRate / 100);
        deposit(interest);
        System.out.println("Interest Added: " + interest);
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("----- Normal Bank Account -----");
        BankAccount b = new BankAccount("ACC101", "Mandeep Kaur", 9000);

        b.deposit(2000);
        System.out.println(b.withdraw(3000));
        b.printDetails();

        System.out.println("\n----- Savings Account -----");
        SavingsAccount s = new SavingsAccount("SAV202", "Mandeep Kaur", 10000, 5);

        s.deposit(5000);
        System.out.println(s.withdraw(20000));
        System.out.println(s.withdraw(3000));

        s.applyInterest();
        s.printDetails();
    }
}
