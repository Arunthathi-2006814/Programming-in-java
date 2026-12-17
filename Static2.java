class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void changeInterestRate(double rate) {
        interestRate = rate;
    }

    static double calculateInterest(double balance) {
        return (balance * interestRate) / 100;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Annual Interest: " + calculateInterest(balance));
        System.out.println();
    }

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        BankAccount a3 = new BankAccount(103, 30000);

        System.out.println("Initial Interest Rate: 6%");
        System.out.println("\nAccount Details Before Rate Change:");

        a1.display();
        a2.display();
        a3.display();

        BankAccount.changeInterestRate(8.0);

        System.out.println("Revised Interest Rate: 8%");
        System.out.println("\nAccount Details After Rate Change:");

        a1.display();
        a2.display();
        a3.display();

    }
}