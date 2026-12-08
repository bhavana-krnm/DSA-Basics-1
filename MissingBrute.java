public class MissingBrute {
    public static void main(String[] args) {
        int[] a = {1, 2, 4, 5};
        int n = 5;
        for (int i = 1; i <= n; i++) {
            int flag = 0;
            for (int j = 0; j < a.length; j++) {
                if (i == a[j]) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                System.out.println("Missing = " + i);
            }
        }
    }
}