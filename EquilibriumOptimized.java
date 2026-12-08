public class EquilibriumOptimized {
    public static void main(String[] args) {
        int[] a = {1, 3, 5, 2, 2};
        int total = 0;
        for(int x:a) {
            total += x;
        }
        int left = 0;
        for(int i=0;i<a.length;i++) {
            int right = total-left-a[i];
            if(left==right) {
                System.out.println(i);
                return;
            }
            left += a[i];
        }
        System.out.println("No equilibrium index");
    }
}