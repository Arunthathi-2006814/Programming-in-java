import java.util.*;

class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculateSalary() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Salary: " + calculateSalary());
    }
}


class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double consultationFee,
           int patientsSeen) {

        super(id, name, salary);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculateSalary() {
        return salary + (consultationFee * patientsSeen);
    }

    @Override
    void display() {
        System.out.println("\n--- Doctor ---");
        super.display();
        System.out.println("Specialization: " + specialization);
    }
}


class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    @Override
    double calculateSalary() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }
        return salary;
    }

    @Override
    void display() {
        System.out.println("\n--- Nurse ---");
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
    }
}


class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);

        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculateSalary() {
        return salary + (certifications * 1000);
    }

    @Override
    void display() {
        System.out.println("\n--- Technician ---");
        super.display();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
    }
}


public class Inheritance8 {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(101, "Arun", 50000,
                "Cardiologist", 500, 20));

        staffList.add(new Nurse(102, "Priya", 25000,
                "Night", 5));

        staffList.add(new Technician(103, "Kumar", 30000,
                "Blood Lab", 3));

        System.out.println("===== HOSPITAL PAYROLL REPORT =====");

        for (Staff s : staffList) {
            s.display();
        }
    }
}