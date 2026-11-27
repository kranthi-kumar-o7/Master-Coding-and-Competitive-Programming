
import java.util.*;

class Missing1 {

    public static int missing(int a[], int n) {
        int s = 0;

        for (int i = 1; i <= n; i++) {
            s ^= i;
        }

        for (int i = 0; i < n - 1; i++) {
            s ^= a[i];
        }

        return s;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();

        int a[] = new int[n - 1];

        System.out.println("enter array elements ");
        for (int i = 0; i < n - 1; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("missing value is " + missing(a, n));
    }
}
