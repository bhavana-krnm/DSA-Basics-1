public class PowerOfTwo_Optimized {
    public static void main(String[] args) {
        int n = 16;
        boolean result = n>0 && (n&(n-1))==0;
        System.out.println(result ? "Power of 2" : "Not Power of 2");
    }
}