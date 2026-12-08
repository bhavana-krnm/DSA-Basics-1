public class ArrayDuplicateCheckBrute  {
    public static void main(String[] args) {
        int[] a = {10, 10, 20, 20, 30, 40, 40};
        int[] b = new int[a.length];
        int k = 0;
        for (int i = 0; i < a.length; i++) {
            int flag = 0;
            for (int j = 0; j < k; j++) {
                if (a[i] == b[j]) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                b[k++] = a[i];
            }
        }
        for (int i = 0; i < k; i++) {
            System.out.print(b[i] + " ");
        }
    }
}