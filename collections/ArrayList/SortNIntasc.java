
import java.util.*;

class SortNIntasc {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int val : a) {
            System.out.print(val + " ");
        }
        Arrays.sort(a);
        System.out.println("\nAFTER SORTING");
        for (int val : a) {
            System.out.print(val + " ");
        }
    }
}
