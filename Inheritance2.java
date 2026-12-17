class BankAccount {
    int accNo;
    String name;
    double balance;

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minBalance;

    SavingsAccount(BankAccount b, double rate, double min) {
        super(b.accNo, b.name, b.balance);
        interestRate = rate;
        minBalance = min;
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Withdrawal Rejected");
            System.out.println("Minimum Balance Required: " + minBalance);
        }
    }

    void addInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Added: " + interest);
        System.out.println("Final Balance: " + balance);
    }
}

class Inheritance2 {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(101, "Arun", 10000);
        SavingsAccount s1 = new SavingsAccount(b, 5, 2000);
        SavingsAccount s2 = new SavingsAccount(b, 5, 2000);

        System.out.println("Account 1:");
        s1.withdraw(3000);  // Successful

        System.out.println("\nAccount 2:");
        s2.withdraw(9000);  // Rejected

        System.out.println("\nInterest Calculation:");
        s1.addInterest();
    }
}
