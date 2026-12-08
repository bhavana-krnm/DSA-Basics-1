public class PrimeOptimized {
    public static void main(String[] args) {
        int n = 17;
        int flag = 1;
        if (n <= 1) {
            flag = 0;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                flag = 0;
                break;
            }
        }
        if (flag == 1) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}