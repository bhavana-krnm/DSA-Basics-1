import java.util.*;

public class TwoSumOptimized {
    public static void main(String[] args) {
        int[] a = {2, 7, 11, 15};
        int target = 9;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<a.length;i++) {
            int need = target-a[i];
            if(set.contains(need)) {
                System.out.println((i)+" "+a[i]);
                return;
            }
            set.add(a[i]);
        }
    }
}