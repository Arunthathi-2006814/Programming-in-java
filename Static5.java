class Customer {

    int cartCount = 0;
    static int totalProducts = 0;

    void addProduct(int count) {
        cartCount = cartCount + count;
        totalProducts = totalProducts + count;
    }

    void display() {
        System.out.println("Products in cart: " + cartCount);
    }

    static void displayTotal() {
        System.out.println("Overall Products: " + totalProducts);
    }
}

public class Static5 {
    public static void main(String[] args) {

        Customer c1 = new Customer();
        Customer c2 = new Customer();
        Customer c3 = new Customer();

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        System.out.println("Customer 1:");
        c1.display();

        System.out.println("Customer 2:");
        c2.display();

        System.out.println("Customer 3:");
        c3.display();

        Customer.displayTotal();
    }
}