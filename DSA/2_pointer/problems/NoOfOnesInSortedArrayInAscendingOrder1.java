
import java.util.*;

public class NoOfOnesInSortedArrayInAscendingOrder1 {

    public static int search(int a[], int n) {
        int l = 0, h = n - 1, res = -1;
        while (l <= h) {
            int m = l + (h - l) / 2;
            if (a[m] == 1) {
                res = m;
                h = m - 1;
            } else if (a[m] > 0) {
                h = m - 1;
            } else {
                l = m + 1;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter no.of elements");
        int n = scanner.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }
        System.out.print(search(a, n));
    }
}
