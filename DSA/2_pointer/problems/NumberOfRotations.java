
import java.util.*;

class NumberOfRotations {

    static int rotations(int a[], int n) {
        int l = 0;
        int h = n - 1;

        while (l <= h) {
            int m = l + (h - l) / 2;
            if (a[l] > a[m] && a[m] < a[h]) {
                if (a[m - 1] > a[m] && a[m + 1] >= a[m]) {
                    return m;
                } else if (a[m - 1] < a[m]) {
                    h = m - 1;
                } else {
                    return m + 1;
                }
            } else {
                l = m + 1;
            }
        }
        return 0;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size:");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("number of rotations " + rotations(a, n));
    }
}
