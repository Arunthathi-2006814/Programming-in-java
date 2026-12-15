import java.util.Arrays;

public class Arrays7 {

    
    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] header1 = {(byte) 200};
        byte[] header2 = {(byte) 50};
        byte[] header3 = {(byte) 127};

        
        assert compareUnsignedHeaders(header1, header2) > 0
                : "200 should be greater than 50";

        assert compareUnsignedHeaders(header1, header3) > 0
                : "200 should be greater than 127";

        System.out.println("200 > 50: " +
                (compareUnsignedHeaders(header1, header2) > 0));

        System.out.println("200 > 127: " +
                (compareUnsignedHeaders(header1, header3) > 0));

        System.out.println("All assertions passed!");
    }
}