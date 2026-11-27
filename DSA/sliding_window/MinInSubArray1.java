//bruteforce

import java.util.*;

class MinInSubArray1 {

    static int[] minWindow1(int a[], int n, int k) {
        int res[] = new int[n - k + 1];
        int p = 0;
        for (int i = 0; i <= n - k; i++) {
            int min = a[n - 1];
            for (int j = i; j < i + k; j++) {
                if (a[j] < min) {
                    min = a[j];
                }
            }
            res[p++] = min;
        }
        return res;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter size of window: ");
        int k = sc.nextInt();
        int r[] = minWindow1(a, n, k);
        System.out.println("Minimum of windows is:");
        for (int val : r) {
            System.out.print(val + " ");
        }
    }
}
