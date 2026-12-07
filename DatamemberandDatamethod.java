class Student {

    // 3 Data Members
    int rollNo;
    String name;
    double mark;

    // Method 1
    void getData() {
        rollNo = 101;
        name = "Arun";
        mark = 85.5;
    }

    // Method 2
    void displayName() {
        System.out.println("Name: " + name);
    }

    // Method 3
    void displayRollNo() {
        System.out.println("Roll Number: " + rollNo);
    }

    // Method 4
    void displayMark() {
        System.out.println("Mark: " + mark);
    }
}

public class DatamemberandDatamethod {
    public static void main(String[] args) {

        Student obj = new Student();

        obj.getData();
        obj.displayName();
        obj.displayRollNo();
        obj.displayMark();
    }
}