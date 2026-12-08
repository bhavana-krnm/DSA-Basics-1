import java.util.HashMap;

public class FrequencyOptimized {
    public static void main(String[] args) {
        int[] a = {10, 20, 10, 30, 10, 20};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }
        int key = 10;
        System.out.println("Frequency = " + map.getOrDefault(key, 0));
    }
}