import java.util.Scanner;
public class SubBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();
        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();
        int n = Math.max(a.length(), b.length());
        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');
        StringBuilder ones = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (b.charAt(i) == '0')
                ones.append('1');
            else
                ones.append('0');
        }
        StringBuilder twos = new StringBuilder(ones);
        int carry = 1;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (twos.charAt(i) - '0') + carry;
            twos.setCharAt(i, (char) ((sum % 2) + '0'));
            carry = sum / 2;
        }
        StringBuilder result = new StringBuilder();
        carry = 0;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + carry;
            result.append(sum % 2);
            carry = sum / 2;
        }
        result.reverse();

        if (carry == 1) {
            System.out.println("Subtraction Result: " + result);
        } else {
            System.out.println("Subtraction Result: -" + twosComplement(result.toString()));
        }
        sc.close();
    }
    static String twosComplement(String binary) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < binary.length(); i++) {
            sb.append(binary.charAt(i) == '0' ? '1' : '0');
        }
        int carry = 1;
        for (int i = sb.length() - 1; i >= 0; i--) {
            int sum = (sb.charAt(i) - '0') + carry;
            sb.setCharAt(i, (char) ((sum % 2) + '0'));
            carry = sum / 2;
        }
        return sb.toString();
    }
}