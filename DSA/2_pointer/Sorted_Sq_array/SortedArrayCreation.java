//your given a sorted array of integers now find and return squares of that array in sorted order

import java.util.*;

class SortedArrayCreation {

    static int[] square(int n, int a[]) {
        int s[] = new int[n];
        int l = 0;
        int r = n - 1;
        int k = n - 1;
        while (l <= r) {
            int sq1 = a[l] * a[l];
            int sq2 = a[r] * a[r];
            if (sq1 < sq2) {
                s[k] = sq2;
                k--;
                r--;
            } else {
                s[k] = sq1;
                l++;
                k--;
            }
        }
        return s;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        int sq[] = new int[n];
        System.out.print("Enter array Elements in sorted order: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Squares array in sorted order are: ");
        sq = square(n, a);
        for (int val : sq) {
            System.out.print(val + " ");
        }
    }
}
