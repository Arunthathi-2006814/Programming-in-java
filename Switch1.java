import java.util.Scanner;

public class Switch1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        System.out.println("\n1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        int temp = num;
        int base;

        switch (choice) {

            case 1:
                base = 2;
                break;

            case 2:
                base = 8;
                break;

            case 3:
                base = 16;
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        String result = "";

        char digits[] = "0123456789ABCDEF".toCharArray();

        if (temp == 0) {
            result = "0";
        }

        while (temp > 0) {

            int remainder = temp % base;

            result = digits[remainder] + result;

            temp = temp / base;
        }

        System.out.println("Converted value: " + result);

        sc.close();
    }
}