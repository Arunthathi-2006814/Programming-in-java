class Vehicle {
    String regNo;
    String brand;
    double rent;

    
    Vehicle() {
        System.out.println("Vehicle Default Constructor");
    }

    
    Vehicle(String regNo, String brand, double rent) {
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;

        System.out.println("Vehicle Parameterized Constructor");
    }

   
    Vehicle(Vehicle v) {
        this.regNo = v.regNo;
        this.brand = v.brand;
        this.rent = v.rent;

        System.out.println("Vehicle Copy Constructor");
    }

    void display() {
        System.out.println("Registration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rent);
    }

    double calculateRent(int days) {
        return rent * days;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    
    Car() {
        super();
        System.out.println("Car Default Constructor");
    }

    
    Car(String regNo, String brand, double rent,
        int seats, boolean ac) {

        super(regNo, brand, rent);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car Parameterized Constructor");
    }

    
    Car(Car c) {
        super(c);

        this.seats = c.seats;
        this.ac = c.ac;

        System.out.println("Car Copy Constructor");
    }

   
    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + (total * 0.10);
        }

        return total;
    }

    void display() {
        super.display();

        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class Inheritance3 {
    public static void main(String[] args) {

        
        System.out.println("\n1. Fully Specified Car");

        Car c1 = new Car("TN38AB1234", "Toyota",
                         2000, 5, true);

        c1.display();
        System.out.println("Total Rent: " +
                           c1.calculateRent(3));


        
        System.out.println("\n2. Placeholder Car");

        Car c2 = new Car();
        c2.display();

        System.out.println("\n3. Copy Car");

        Car c3 = new Car(c1);

        c3.display();
        System.out.println("Total Rent: " +
                           c3.calculateRent(2));
    }
}