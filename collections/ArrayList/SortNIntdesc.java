
import java.util.*;

class SortNIntdesc {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Integer a[] = new Integer[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int val : a) {
            System.out.print(val + " ");
        }
        Arrays.sort(a, Collections.reverseOrder());
        System.out.println("\nAFTER SORTING");
        for (int val : a) {
            System.out.print(val + " ");
        }
    }
}
