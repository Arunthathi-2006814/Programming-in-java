import java.util.Scanner;
public class Switch2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter an operator (+, -, *, /, %): ");
        char op = sc.next().charAt(0);
        switch (op) {
            case '+':
                System.out.println("Result = " + (a + b));
                break;

            case '-':
                System.out.println("Result = " + (a - b));
                break;
            case '*':
                System.out.println("Result = " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Result = " + ((double) a / b));
                } else {
                    System.out.println("Division by zero is not allowed!");
                }
                break;
            case '%':
                if (b != 0) {
                    System.out.println("Result = " + (a % b));
                } else {
                    System.out.println("Modulo by zero is not allowed!");
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }
        sc.close();
    }
}