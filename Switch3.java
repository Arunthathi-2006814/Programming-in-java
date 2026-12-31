import java.util.Scanner;
public class Switch3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();
        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                System.out.println("Working hours: 8 hours");
                break;
            case 6:
                System.out.println("Saturday");
                System.out.println("Working hours: 4 hours");
                break;
            case 7:
                System.out.println("Sunday");
                System.out.println("Holiday - No working hours");
                break;
            default:
                System.out.println("Invalid day number!");
        }
        sc.close();
    }
}