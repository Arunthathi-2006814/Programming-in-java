class ContinueAndBreak2 {
    public static void main(String[] args) {
        int i;
        for (i = 100; i <= 999; i++) {
            if (i % 7 != 0 || i % 11 != 0) {
                continue;
            }
            System.out.println("First three-digit number divisible by 7 and 11 is: " + i);
            break;
        }
        System.out.println("Search completed.");
    }
}