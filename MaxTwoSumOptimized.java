public class MaxTwoSumOptimized {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int x:a) {
            if(x>first) {
                second = first;
                first = x;
            } else if(x>second) {
                second = x;
            }
        }
        System.out.println(first+second);
    }
}