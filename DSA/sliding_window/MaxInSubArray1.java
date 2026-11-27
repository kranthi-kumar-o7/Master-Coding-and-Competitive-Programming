//bruteforce

import java.util.*;

class MaxInSubArray1 {

    static int[] maxWindow1(int a[], int n, int k) {
        int res[] = new int[n - k + 1];
        int p = 0;
        for (int i = 0; i <= n - k; i++) {
            int max = a[0];
            for (int j = i; j < i + k; j++) {
                if (a[j] > max) {
                    max = a[j];
                }
            }
            res[p++] = max;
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
        int r[] = maxWindow1(a, n, k);
        System.out.println("Maximum of windows is:");
        for (int val : r) {
            System.out.print(val + " ");
        }
    }
}
