class Vehicle {

    protected void startEngine() {
        System.out.println("Starting Vehicle Engine");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle Servicing in Progress");
    }
}


class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol Engine Ignition Started");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Petrol Car");
    }
}


class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric Motor Activated");
    }

    @Override
    public double calculateMileage() {
        return 8.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Electric Car");
    }
}


class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol Engine and Electric Motor Activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Hybrid Car");
    }
}

public class Overriding5 {

    public static void main(String[] args) {

        Vehicle v;


        v = new PetrolCar();

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        
        v = new ElectricCar();

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/kWh");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        
        v = new HybridCar();

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();
        v.serviceVehicle();
    }
}