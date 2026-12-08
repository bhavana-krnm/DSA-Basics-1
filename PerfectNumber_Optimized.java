public class PerfectNumber_Optimized {
    public static void main(String[] args) {
        int n = 28, sum = 1;
        for(int i=2;i*i<=n;i++) {
            if(n%i==0) {
                sum += i;
                if(i!=n/i) {
                    sum += n/i;
                }
            }
        }
        System.out.println(n>1 && sum==n ? "Perfect Number" : "Not Perfect Number");
    }
}