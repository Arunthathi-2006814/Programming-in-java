abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }
}


class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}


public class Inheritance7 {
    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(10, 6)
        };

        double maxArea = 0;
        Shape largest = null;

        System.out.println("Shape Areas:");

        for (Shape s : shapes) {

            double a = s.area();

            System.out.println(s.name + " Area: " + a);

            if (a > maxArea) {
                maxArea = a;
                largest = s;
            }
        }

        System.out.println("\nShape with Largest Area:");
        System.out.println(largest.name + " = " + maxArea);
    }
}