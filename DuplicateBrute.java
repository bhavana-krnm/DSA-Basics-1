public class DuplicateBrute {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 20, 40};
        int flag = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 1) {
                break;
            }
        }
        if (flag == 1) {
            System.out.println("Duplicates found");
        } else {
            System.out.println("No duplicates");
        }
    }
}