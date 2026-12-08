import java.util.HashMap;

public class FirstRepeatingOptimized {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 20, 10};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }
        for (int i = 0; i < a.length; i++) {
            if (map.get(a[i]) > 1) {
                System.out.println("First repeating = " + a[i]);
                return;
            }
        }
        System.out.println("No repeating element");
    }
}