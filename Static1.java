
class Student {

    int studentId;
    String name;

    static int totalStudents = 0;

    Student(int id, String n) {
        studentId = id;
        name = n;
        totalStudents++;
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
    }

    static void displayTotalStudents() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}

public class Static1 {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Kavin");
        Student s4 = new Student(104, "Divya");

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
        s4.displayDetails();

        Student.displayTotalStudents();
    }
}
