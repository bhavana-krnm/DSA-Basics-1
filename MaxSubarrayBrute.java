public class MaxSubarrayBrute {
    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int max = Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++) {
            for(int j=i;j<a.length;j++) {
                int sum = 0;
                for(int k=i;k<=j;k++) {
                    sum += a[k];
                }
                max = Math.max(max,sum);
            }
        }
        System.out.println(max);
    }
}