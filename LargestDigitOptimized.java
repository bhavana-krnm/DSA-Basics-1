public class LargestDigitOptimized {
    public static void main(String[] args) {
        int n = 58329;
        int max = 0;
        while (n > 0) {
            int rem = n % 10;
            if (rem > max) {
                max = rem;
            }
            n = n / 10;
        }
        System.out.println("Largest digit = " + max);
    }
}