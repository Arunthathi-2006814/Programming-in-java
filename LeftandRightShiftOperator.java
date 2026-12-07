import java.util.Scanner;

public class LeftandRightShiftOperator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        System.out.print("Enter shift value: ");
        int b = sc.nextInt();

        System.out.println("Left Shift = " + (a << b));
        System.out.println("Right Shift = " + (a >> b));
    }
}