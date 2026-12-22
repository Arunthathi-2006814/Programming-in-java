abstract class Payment {

    final String transactionId;
    double amount;

    
    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    
    static void validateTransaction(double amount) {
        if (amount > 0) {
            System.out.println("Transaction Validation: Successful");
        } else {
            System.out.println("Invalid Transaction Amount");
        }
    }

   
    abstract void processPayment();

    
    void displayDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: Rs." + amount);
    }
}


class CreditCard extends Payment {

    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing Credit Card Payment...");
        System.out.println("Credit Card details verified.");
        System.out.println("Credit Card Payment Successful!");
    }
}


class UPI extends Payment {

    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI Payment...");
        System.out.println("UPI ID verified.");
        System.out.println("UPI Payment Successful!");
    }
}


class NetBanking extends Payment {

    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing Net Banking Payment...");
        System.out.println("Bank credentials verified.");
        System.out.println("Net Banking Payment Successful!");
    }
}


public class Abstract6 {

    public static void main(String[] args) {

        Payment p1 = new CreditCard("CC101", 5000);
        Payment p2 = new UPI("UPI102", 2000);
        Payment p3 = new NetBanking("NB103", 3000);

        System.out.println("----- CREDIT CARD PAYMENT -----");
        Payment.validateTransaction(p1.amount);
        p1.displayDetails();
        p1.processPayment();

        System.out.println("\n----- UPI PAYMENT -----");
        Payment.validateTransaction(p2.amount);
        p2.displayDetails();
        p2.processPayment();

        System.out.println("\n----- NET BANKING PAYMENT -----");
        Payment.validateTransaction(p3.amount);
        p3.displayDetails();
        p3.processPayment();
    }
}