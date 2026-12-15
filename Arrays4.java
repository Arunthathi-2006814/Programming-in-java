import java.util.Arrays;

public class Arrays4 {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        double[] balances = Arrays.copyOf(factors, factors.length);

        // Multiply each factor by initial capital
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        // Calculate cumulative product
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        // Validate finite values
        boolean valid = Arrays.stream(balances)
                              .allMatch(Double::isFinite);

        if (!valid) {
            throw new ArithmeticException("Non-finite balance detected");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 10000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println(Arrays.toString(result));
    }
}