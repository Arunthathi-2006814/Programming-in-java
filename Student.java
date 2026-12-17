class Person {
    String name = "Arun";
}

class Student extends Person {
    void display() {
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}