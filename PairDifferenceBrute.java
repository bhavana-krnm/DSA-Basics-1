public class PairDifferenceBrute {
    public static void main(String[] args) {
        int[] a = {1, 5, 3, 4, 2};
        int k = 2;
        for(int i=0;i<a.length;i++) {
            for(int j=i+1;j<a.length;j++) {
                if(Math.abs(a[i]-a[j])==k) {
                    System.out.println(a[i]+" "+a[j]);
                }
            }
        }
    }
}