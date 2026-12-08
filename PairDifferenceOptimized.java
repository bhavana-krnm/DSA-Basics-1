import java.util.*;

public class PairDifferenceOptimized {
    public static void main(String[] args) {
        int[] a = {1, 5, 3, 4, 2};
        int k = 2;
        HashSet<Integer> set = new HashSet<>();
        for(int x:a) {
            if(set.contains(x+k) || set.contains(x-k)) {
                System.out.println("Pair found with "+x);
            }
            set.add(x);
        }
    }
}