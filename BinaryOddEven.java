import java.util.Scanner;

public class BinaryOddEven { 
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        int temp = num;
        int binary = 0;
        int place = 1;
        int count = 0;

        // Convert decimal to binary
        while (temp > 0) {

            int remainder = temp % 2;

            if (remainder == 1) {
                count++;
            }

            binary = binary + remainder * place;

            place = place * 10;

            temp = temp / 2;
        }

        System.out.println("Binary equivalent: " + binary);

        // Check even or odd
        if (count % 2 == 0) {
            System.out.println("Number of 1s is EVEN");
        } else {
            System.out.println("Number of 1s is ODD");
        }

        System.out.println("Total number of 1s: " + count);

        sc.close();
    }
}