//Given array of n integers and k, find max among minimum  of each subarray of size. Return max using bruteforce

import java.util.*;

class MinInMinSubarrays1 {

    static int min(int a[], int n, int k) {
        int m = Integer.MAX_VALUE;
        for (int i = 0; i <= n - k; i++) {
            int wm = Integer.MAX_VALUE;
            for (int j = i; j < i + k; j++) {
                if (a[j] < wm) {
                    wm = a[j];
                }
            }
            if (wm < m) {
                m = wm;
            }
        }
        return m;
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
        System.out.print("Min of Min subarrays is: " + min(a, n, k));
    }
}
