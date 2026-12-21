class Employee {

    int empId;
    String empName;
    double basicSalary;

    Employee(int empId, String empName, double basicSalary) {
        this.empId = empId;
        this.empName = empName;
        this.basicSalary = basicSalary;
    }

    protected double calculateSalary() {
        return basicSalary;
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    protected double calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {

    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name, 0);
        this.workingDays = days;
        this.dailyWage = wage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name, 0);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class Overriding1 {

    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Permanent Employee Salary: " + e.calculateSalary());

        e = new ContractEmployee(102, "Rahul", 20, 800);
        System.out.println("Contract Employee Salary: " + e.calculateSalary());

        e = new Intern(103, "Priya");
        System.out.println("Intern Salary: " + e.calculateSalary());
    }
}