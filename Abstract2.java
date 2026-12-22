abstract class BankAccount {

    final int accountNumber;
    final double minimumBalance;

    double balance;

    BankAccount(int accountNumber, double balance,
                double minimumBalance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.minimumBalance = minimumBalance;
    }

    
    void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;

            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    
    abstract void withdraw(double amount);

    
    void displayBalance() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}


class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {

        super(accountNumber, balance, 1000);
    }

    @Override
    void withdraw(double amount) {

        if (amount > 0 && balance - amount >= minimumBalance) {

            balance = balance - amount;

            System.out.println("Savings Withdrawal Successful");
        } else {

            System.out.println("Withdrawal Failed: Minimum balance must be maintained");
        }
    }
}


class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {

        super(accountNumber, balance, 0);
    }

    @Override
    void withdraw(double amount) {

        if (amount > 0 && balance >= amount) {

            balance = balance - amount;

            System.out.println("Current Account Withdrawal Successful");
        } else {

            System.out.println("Insufficient Balance");
        }
    }
}


public class Abstract2 {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(123456, 10000);

        CurrentAccount c = new CurrentAccount(654321, 20000);

        System.out.println("SAVINGS ACCOUNT");

        s.displayBalance();

        s.deposit(2000);

        s.withdraw(5000);

        s.displayBalance();

        System.out.println();

        System.out.println("CURRENT ACCOUNT");

        c.displayBalance();

        c.deposit(3000);

        c.withdraw(22000);

        c.displayBalance();
    }
}