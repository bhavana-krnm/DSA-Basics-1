import java.util.Arrays;

public class MergeBrute {
    public static void main(String[] args) {
        int[] a = {10, 30, 50};
        int[] b = {20, 40, 60};
        int[] c = new int[a.length + b.length];
        int k = 0;
        for (int i = 0; i < a.length; i++) {
            c[k++] = a[i];
        }
        for (int i = 0; i < b.length; i++) {
            c[k++] = b[i];
        }
        Arrays.sort(c);
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}