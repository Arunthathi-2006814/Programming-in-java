import java.util.Scanner;

class FundTransfer {

    // 1. NEFT Transfer
    void transfer(long accountNumber, double amount) {
        System.out.println("NEFT Transfer Successful");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Transaction Charges: Rs.0");
    }

    // 2. UPI Transfer
    void transfer(String upiId, double amount) {
        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Amount should not exceed Rs.1,00,000");
        } else {
            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: Rs." + amount);
        }
    }

    // 3. IMPS Transfer
    void transfer(long accountNumber, double amount, boolean isImmediate) {
        if (isImmediate) {
            double gst = 5 * 18 / 100.0;
            double charges = 5 + gst;
            double total = amount + charges;

            System.out.println("IMPS Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transfer Amount: Rs." + amount);
            System.out.println("Transaction Charges: Rs." + charges);
            System.out.println("Total Deduction: Rs." + total);
        } else {
            transfer(accountNumber, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transfer(String mobileNumber, int amount) {
        System.out.println("Mobile Wallet Transfer Successful");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Amount: Rs." + amount);
    }
}

public class OverloadedMethods {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FundTransfer obj = new FundTransfer();

        // NEFT
        obj.transfer(1234567890L, 5000.0);

        // UPI
        obj.transfer("arun@upi", 50000.0);

        // IMPS
        obj.transfer(9876543210L, 10000.0, true);

        // Mobile Wallet
        obj.transfer("9876543210", 2000);

        sc.close();
    }
}