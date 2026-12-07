import java.util.Scanner;

public class AlexStore {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int ar[] = new int[n];

        System.out.println("Enter sock colours:");

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int count = 0;

        for (int i = 0; i < n; i++) {

            if (ar[i] != 0) {

                for (int j = i + 1; j < n; j++) {

                    if (ar[i] == ar[j]) {

                        count++;

                        ar[i] = 0;
                        ar[j] = 0;

                        break;
                    }
                }
            }
        }

        System.out.println("Total pairs: " + count);

        sc.close();
    }
}