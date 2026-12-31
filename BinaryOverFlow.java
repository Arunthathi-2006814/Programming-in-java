import java.util.Scanner;

public class BinaryOverFlow {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        int a = sc.nextInt();

        System.out.print("Enter second binary number: ");
        int b = sc.nextInt();

        System.out.print("Enter fixed bit size: ");
        int n = sc.nextInt();

        int carry = 0;
        int result = 0;
        int place = 1;

        for (int i = 0; i < n; i++) {

            int bit1 = a % 10;
            int bit2 = b % 10;

            int sum = bit1 + bit2 + carry;

            int digit = sum % 2;

            carry = sum / 2;

            result = result + digit * place;

            place = place * 10;

            a = a / 10;
            b = b / 10;
        }

        System.out.println("Binary addition result: " + result);

        if (carry == 1) {
            System.out.println("Overflow occurred!");
        } else {
            System.out.println("No overflow occurred.");
        }

        sc.close();
    }
}