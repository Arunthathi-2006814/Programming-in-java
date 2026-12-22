abstract class Employee {

    final int employeeId;
    final String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
    }

    abstract double calculateSalary();
}


class TeachingStaff extends Employee {

    double basicSalary;
    double allowance;

    TeachingStaff(int employeeId, String name,
                  double basicSalary, double allowance) {

        super(employeeId, name);

        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}


class AdministrativeStaff extends Employee {

    double basicSalary;
    double bonus;

    AdministrativeStaff(int employeeId, String name,
                        double basicSalary, double bonus) {

        super(employeeId, name);

        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}


public class Abstract1 {

    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff(
            101, "Arun", 30000, 5000
        );

        AdministrativeStaff a = new AdministrativeStaff(
            102, "Priya", 25000, 3000
        );

        System.out.println("TEACHING STAFF");

        t.displayDetails();
        System.out.println("Salary: " + t.calculateSalary());

        System.out.println();

        System.out.println("ADMINISTRATIVE STAFF");

        a.displayDetails();
        System.out.println("Salary: " + a.calculateSalary());
    }
}