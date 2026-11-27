//Given array of n integers and k, find max and min among the maximum of each subarray of size k. Using SWA with Deque.

import java.util.*;

class MaxMinInMaxSubarrays4 {

    static int[] maxAndMin(int[] a, int n, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int maxOfMaxes = Integer.MIN_VALUE;
        int minOfMaxes = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k + 1) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            if (i >= k - 1) {
                int windowMax = a[dq.peekFirst()];
                maxOfMaxes = Math.max(maxOfMaxes, windowMax);
                minOfMaxes = Math.min(minOfMaxes, windowMax);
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
        System.out.println("Max of Max subarrays is: " + result[0]);
        System.out.println("Min of Max subarrays is: " + result[1]);
    }
}
