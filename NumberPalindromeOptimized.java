public class NumberPalindromeOptimized {
    public static void main(String[] args) {
        int n = 121, temp = n;
        int first = n, last = n%10;
        while(first>=10) {
            first /= 10;
        }
        System.out.println(first==last ? "Palindrome" : "Not Palindrome");
    }
}