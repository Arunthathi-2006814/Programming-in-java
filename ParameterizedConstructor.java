import java.util.Scanner;

class Series {

    int x, n;

    Series(int a, int b) {
        x = a;
        n = b;
    }

    void display() {
        double sum = 1;

        for (int i = 1; i <= n; i++) {
            sum = sum + (1.0 / Math.pow(x, i));
        }

        System.out.println("Sum = " + sum);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x value: ");
        int x = sc.nextInt();

        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        Series obj = new Series(x, n);

        obj.display();
    }
}