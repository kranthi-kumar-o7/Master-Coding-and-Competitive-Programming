
import java.util.*;

public class Ceil2 {

    public static int search(int a[], int n, int x) {
        int l = 0, h = n - 1, rs = -1;
        while (l <= h) {
            int m = l + (h - l) / 2;
            if (a[m] < x) {
                l = m + 1;
            } else {
                h = m - 1;
                rs = a[m];
            }
        }
        return rs;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter no.of elements");
        int n = scanner.nextInt();
        int a[] = new int[n];
        System.out.println("enter array elements");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }
        System.out.println("enter x value");
        int x = scanner.nextInt();
        System.out.print(search(a, n, x));
    }
}
