public class ArmstrongOptimized {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int digits = 0;
        int sum = 0;
        int t = n;

        while (t > 0) {
            digits++;
            t = t / 10;
        }

        while (temp > 0) {
            int rem = temp % 10;
            sum += (int)Math.pow(rem, digits);
            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}