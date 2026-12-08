public class ArmstrongBrute {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int[] a = new int[10];
        int count = 0;

        while (temp > 0) {
            a[count] = temp % 10;
            count++;
            temp = temp / 10;
        }

        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += (int)Math.pow(a[i], count);
        }

        if (sum == n) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}