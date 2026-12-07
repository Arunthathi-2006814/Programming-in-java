import java.util.Scanner;

public class Array2D {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get number of rows and columns
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        // Get array elements from user
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Initialize boundaries
        int top = 0;
        int bottom = r - 1;
        int left = 0;
        int right = c - 1;

        // Print array in spiral form
        while (top <= bottom && left <= right) {

            // 1. Print top row (Left to Right)
            for (int i = left; i <= right; i++) {
                System.out.print(a[top][i] + " ");
            }
            top++;

            // 2. Print right column (Top to Bottom)
            for (int i = top; i <= bottom; i++) {
                System.out.print(a[i][right] + " ");
            }
            right--;

            // 3. Print bottom row (Right to Left)
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(a[bottom][i] + " ");
                }
                bottom--;
            }

            // 4. Print left column (Bottom to Top)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(a[i][left] + " ");
                }
                left++;
            }
        }

        sc.close();
    }
}