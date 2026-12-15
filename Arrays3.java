import java.util.Arrays;

public class Arrays3 {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40, 50};

        byte[] replica = {10, 20, 35, 40, 50};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First mismatch index: " + result);

        byte[] a = {10, 20, 30};
        byte[] b = {10, 20, 30};

        System.out.println("Identical arrays: " + firstDiffIndex(a, b));

        byte[] x = {10, 20, 30};
        byte[] y = {10, 20, 30, 40};

        System.out.println("Prefix mismatch index: " + firstDiffIndex(x, y));
    }
}