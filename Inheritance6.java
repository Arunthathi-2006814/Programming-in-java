class Institution {

    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution object created");
    }

    void cleanUp() {
        System.out.println("Institution object cleaned up");
    }
}

class College extends Institution {

    String affiliatedUniversity;
    int numberOfDepartments;

    College(String name, String location,
            String affiliatedUniversity, int numberOfDepartments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;

        System.out.println("College object created");
    }

    @Override
    void cleanUp() {
        System.out.println("College object cleaned up");
        super.cleanUp();
    }
}

class Department extends College {

    String deptName;
    String hod;

    Department(String name, String location,
               String affiliatedUniversity, int numberOfDepartments,
               String deptName, String hod) {

        super(name, location, affiliatedUniversity, numberOfDepartments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department object created");
    }

    @Override
    void cleanUp() {
        System.out.println("Department object cleaned up");
        super.cleanUp();
    }
}

public class Inheritance6 {

    public static void main(String[] args) {

        Department d = new Department(
            "Hindusthan Institution",
            "Coimbatore",
            "Anna University",
            8,
            "Computer Science",
            "Dr. Sam"
        );

        System.out.println("\n--- Cleanup Process ---");

        d.cleanUp();

        d = null;
    }
}