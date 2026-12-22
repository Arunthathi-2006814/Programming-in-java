abstract class Employee {
    String name;
    double salary;
    int absentDays;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void recordAttendance(int days) {
        absentDays = days;
    }

    abstract double calculateDeduction();

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + salary);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Deduction: Rs." + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {
    PermanentEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateDeduction() {
        return (salary / 30) * absentDays;
    }
}

class ContractEmployee extends Employee {
    ContractEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateDeduction() {
        return (salary / 30) * absentDays * 1.5;
    }
}

public class Abstract8 {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee("Arun", 30000);
        Employee e2 = new ContractEmployee("Kumar", 30000);

        e1.recordAttendance(2);
        e2.recordAttendance(2);

        System.out.println("PERMANENT EMPLOYEE");
        e1.displayDetails();

        System.out.println("\nCONTRACT EMPLOYEE");
        e2.displayDetails();
    }
}