import java.util.Scanner;

public class Print5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("The 5 inputs are:");

        for (int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }
    }
}