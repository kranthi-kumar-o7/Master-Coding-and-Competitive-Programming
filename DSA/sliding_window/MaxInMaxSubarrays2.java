//Given array of n integers and k, find max among maximum of each subarray of size. Return max using SWA

import java.util.*;

class MaxInMaxSubarrays2 {

    static int max(int a[], int n, int k) {

        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int i = 0; i < k; i++) {
            tm.put(a[i], i);
        }
        int m = tm.lastKey();
        for (int i = 1; i <= n - k; i++) {
            tm.remove(a[i - 1]);
            tm.put(a[i + k - 1], i + k - 1);
            if (tm.lastKey() > m) {
                m = tm.lastKey();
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
        System.out.print("Max of Max subarrays is: " + max(a, n, k));
    }
}
