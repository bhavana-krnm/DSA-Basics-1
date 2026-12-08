public class FrequencyBrute {
    public static void main(String[] args) {
        int[] a = {10, 20, 10, 30, 10, 20};
        int key = 10;
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) {
                count++;
            }
        }
        System.out.println("Frequency = " + count);
    }
}