import java.util.Scanner;
class ContinueAndBreak1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting limit: ");
        int start = sc.nextInt();
        System.out.print("Enter ending limit: ");
        int end = sc.nextInt();
        System.out.println("Prime numbers are:");
        for (int i = start; i <= end; i++) {
            if (i > 50) {
                break;
            }
            if (i < 2) {
                continue;
            }
            boolean isPrime = true;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (!isPrime) {
                continue;
            }
            System.out.print(i + " ");
        }
        sc.close();
    }
}