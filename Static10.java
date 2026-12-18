
class Product {

    int productId;
    String name;
    double price;

    static double taxPercentage;

    
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded!");
        System.out.println("Initial Tax: " + taxPercentage + "%");
        System.out.println();
    }

    
    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    
    static void changeTax(double tax) {
        taxPercentage = tax;
        System.out.println("Tax Percentage Updated: " + taxPercentage + "%");
    }

   
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + calculateFinalPrice(price));
        System.out.println();
    }
}

public class Static10 {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Keyboard", 1000);

        System.out.println("Before Tax Revision:");
        p1.display();
        p2.display();
        p3.display();

        // Change tax percentage
        Product.changeTax(10);

        System.out.println("\nAfter Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        // Calculate without creating an object
        double result = Product.calculateFinalPrice(5000);

        System.out.println("Final Price Without Object: " + result);
    }
}
