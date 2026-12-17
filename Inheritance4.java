
class Person1 {
    String name;
    int age;

    Person1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student1 extends Person1 {
    int rollNumber;
    String department;

    Student1(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student1 {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber,
                    String department, double cgpa, String thesisTitle) {

        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

public class Inheritance4 {
    public static void main(String[] args) {

        GraduateStudent s = new GraduateStudent(
            "Arun", 22, 101, "CSE", 8.8, "Artificial Intelligence"
        );

        s.display();
    }
}
