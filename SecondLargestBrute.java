import java.util.Arrays;

public class SecondLargestBrute {
    public static void main(String[] args) {
        int[] a = {10, 50, 30, 40, 50};
        Arrays.sort(a);
        int largest = a[a.length - 1];
        int i = a.length - 2;
        while (i >= 0 && a[i] == largest) {
            i--;
        }
        if (i >= 0) {
            System.out.println("Second largest = " + a[i]);
        } else {
            System.out.println("No second largest element");
        }
    }
}