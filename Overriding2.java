import java.io.IOException;

class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) throws IOException {
        if (amount <= balance) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Insufficient balance");
            return balance;
        }
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) throws IOException {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Minimum balance of Rs.5000 must be maintained");
            return balance;
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) throws IOException {
        if (balance - amount >= -50000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Overdraft limit exceeded");
            return balance;
        }
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public double withdraw(double amount) throws IOException {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Withdrawal limit exceeded");
            return balance;
        }
    }
}

public class Overriding2 {
    public static void main(String[] args) throws IOException {

        BankAccount b;

        b = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + b.withdraw(10000));

        b = new CurrentAccount(102, 20000);
        System.out.println("Current Balance: " + b.withdraw(30000));

        b = new SeniorCitizenAccount(103, 10000);
        System.out.println("Senior Citizen Balance: " + b.withdraw(11000));
    }
}
