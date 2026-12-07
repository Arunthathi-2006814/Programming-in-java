import java.util.Scanner;5

public class thirdSmallestno {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (a[i] < smallest) {
                third = second;
                second = smallest;
                smallest = a[i];
            }
            else if (a[i] < second && a[i] != smallest) {
                third = second;
                second = a[i];
            }
            else if (a[i] < third && a[i] != second && a[i] != smallest) {
                third = a[i];
            }
        }

        System.out.println("Third smallest number: " + third);
    }
}