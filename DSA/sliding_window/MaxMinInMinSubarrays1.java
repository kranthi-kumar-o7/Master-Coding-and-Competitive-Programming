//Given array of n integers and k, find max and min among the maximum of each subarray of size k. Brute force.

import java.util.*;

class MaxMinInMinSubarrays1 {

    static int[] maxAndMin(int[] a, int n, int k) {
        int maxOfMaxes = Integer.MIN_VALUE;
        int minOfMaxes = Integer.MAX_VALUE;
        for (int i = 0; i <= n - k; i++) {
            int windowMax = Integer.MAX_VALUE;
            for (int j = i; j < i + k; j++) {
                if (a[j] < windowMax) {
                    windowMax = a[j];
                }
            }
            if (windowMax > maxOfMaxes) {
                maxOfMaxes = windowMax;
            }
            if (windowMax < minOfMaxes) {
                minOfMaxes = windowMax;
            }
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
