public class CountVowelsOptimized {
    public static void main(String[] args) {
        String s = "education";
        int count = 0;
        String vowels = "aeiouAEIOU";
        for(char c:s.toCharArray()) {
            if(vowels.indexOf(c)!=-1) {
                count++;
            }
        }
        System.out.println(count);
    }
}