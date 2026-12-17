class Consumer {

    int consumerNumber;
    int unitsConsumed;

    static double pricePerUnit = 5.50;

    Consumer(int number, int units) {
        consumerNumber = number;
        unitsConsumed = units;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Bill Amount: Rs." + calculateBill(unitsConsumed));
    }

    static void updateRate(double rate) {
        pricePerUnit = rate;
    }

    static double calculateBill(int units) {
        return units * pricePerUnit;
    }
}

public class Static6 {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("Initial Electricity Rate: Rs." + Consumer.pricePerUnit);

        System.out.println("\nInitial Bills:");
        c1.display();
        c2.display();
        c3.display();

        Consumer.updateRate(6.50);

        System.out.println("\nUpdated Electricity Rate: Rs." + Consumer.pricePerUnit);

        System.out.println("\nUpdated Bills:");
        c1.display();
        c2.display();
        c3.display();

        System.out.println("\nBill without object: Rs." + Consumer.calculateBill(50));
    }
}