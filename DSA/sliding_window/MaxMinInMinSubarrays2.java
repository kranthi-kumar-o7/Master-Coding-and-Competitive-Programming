//Given array of n integers and k, find max and min among the maximum of each subarray of size k. Using SWA with TreeMap.

import java.util.*;

class MaxMinInMinSubarrays2 {

    static int[] maxAndMin(int[] a, int n, int k) {
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int i = 0; i < k; i++) {
            tm.merge(a[i], 1, Integer::sum);
        }
        int maxOfMaxes = tm.firstKey();
        int minOfMaxes = tm.firstKey();
        for (int i = 1; i <= n - k; i++) {
            int out = a[i - 1];
            if (tm.merge(out, -1, Integer::sum) == 0) {
                tm.remove(out);
            }
            tm.merge(a[i + k - 1], 1, Integer::sum);
            int windowMax = tm.firstKey();
            maxOfMaxes = Math.max(maxOfMaxes, windowMax);
            minOfMaxes = Math.min(minOfMaxes, windowMax);
        }
        return new int[]{maxOfMaxes, minOfMaxes};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter size of window: ");
        int k = sc.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Window size must be between 1 and " + n + ".");
            return;
        }

        int[] result = maxAndMin(a, n, k);
        System.out.println("Max of Min subarrays is: " + result[0]);
        System.out.println("Min of Min subarrays is: " + result[1]);
    }
}
