public class PowerOfTwo_Brute {
    public static void main(String[] args) {
        int n = 16;
        boolean result = false;
        while(n>1) {
            if(n%2!=0) {
                break;
            }
            n /= 2;
        }
        result = n==1;
        System.out.println(result ? "Power of 2" : "Not Power of 2");
    }
}