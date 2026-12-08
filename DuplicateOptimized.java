import java.util.HashSet;

public class DuplicateOptimized {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 20, 40};
        HashSet<Integer> set = new HashSet<>();
        int flag = 0;
        for (int i = 0; i < a.length; i++) {
            if (set.contains(a[i])) {
                flag = 1;
                break;
            }
            set.add(a[i]);
        }
        if (flag == 1) {
            System.out.println("Duplicates found");
        } else {
            System.out.println("No duplicates");
        }
    }
}