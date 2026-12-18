class Vehicle {

    int registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(int number, String type) {
        registrationNumber = number;
        vehicleType = type;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    static void displayCount() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
}

public class Static7 {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle(101, "Car");
        Vehicle v2 = new Vehicle(102, "Bike");
        Vehicle v3 = new Vehicle(103, "Car");

        System.out.println("Vehicle Details:");

        v1.display();
        v2.display();
        v3.display();

        System.out.println();

        Vehicle.displayCount();

        System.out.println("\nCategory Comparison:");

        System.out.println("Vehicle 1 and Vehicle 2: "
                + Vehicle.compareCategory(v1, v2));

        System.out.println("Vehicle 1 and Vehicle 3: "
                + Vehicle.compareCategory(v1, v3));
    }
}