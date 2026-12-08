public class FirstRepeatingBrute {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 20, 10};
        int found = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    System.out.println("First repeating = " + a[i]);
                    found = 1;
                    break;
                }
            }
            if (found == 1) {
                break;
            }
        }
        if (found == 0) {
            System.out.println("No repeating element");
        }
    }
}