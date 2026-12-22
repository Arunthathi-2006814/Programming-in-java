abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {

        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRentalAmount(int days);

    void displayDetails() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}


class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {

        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRentalAmount(int days) {

        return rentalRate * days + 500;
    }

    @Override
    void displayDetails() {

        System.out.println("Vehicle Type: Car");
        super.displayDetails();
    }
}


class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {

        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRentalAmount(int days) {

        return rentalRate * days + 100;
    }

    @Override
    void displayDetails() {

        System.out.println("Vehicle Type: Bike");
        super.displayDetails();
    }
}


public class Abstract4 {

    public static void main(String[] args) {

        Car c1 = new Car("TN38AB1234", 2000);

        Bike b1 = new Bike("TN38CD5678", 500);

        int days = 3;

        System.out.println("----- CAR DETAILS -----");

        c1.displayDetails();

        System.out.println("Rental Days: " + days);

        System.out.println("Total Rental Amount: "
                + c1.calculateRentalAmount(days));

        System.out.println();

        System.out.println("----- BIKE DETAILS -----");

        b1.displayDetails();

        System.out.println("Rental Days: " + days);

        System.out.println("Total Rental Amount: "
                + b1.calculateRentalAmount(days));
    }
}