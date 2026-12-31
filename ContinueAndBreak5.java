import java.util.Scanner;
class ContinueAndBreak5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPassword = "java123";
        boolean login = false;
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter password: ");
            String password = sc.nextLine();
            if (password.equals(correctPassword)) {
                System.out.println("Login successful!");
                login = true;
                break;
            } else {
                System.out.println("Incorrect password!");
                System.out.println("Attempts remaining: " + (3 - i));
            }
        }
        if (!login) {
            System.out.println("Maximum attempts reached. Access denied!");
        }
        sc.close();
    }
}