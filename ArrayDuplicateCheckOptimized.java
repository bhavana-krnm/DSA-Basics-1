import java.util.*;

public class ArrayDuplicateCheckOptimized {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 2, 4};
        HashSet<Integer> set = new HashSet<>();
        boolean found = false;
        for(int x:a) {
            if(!set.add(x)) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "Duplicates Found" : "No Duplicates");
    }
}