public class LargestDigitBrute {
    public static void main(String[] args) {
        int n = 58329;
        int temp = n;
        int[] a = new int[10];
        int count = 0;
        while (temp > 0) {
            a[count] = temp % 10;
            count++;
            temp = temp / 10;
        }
        int max = a[0];
        for (int i = 1; i < count; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println("Largest digit = " + max);
    }
}