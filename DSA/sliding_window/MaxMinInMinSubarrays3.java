//Given array of n integers and k, find max and min among the maximum of each subarray of size k. Using SWA with PriorityQueue.

import java.util.*;

class SortByValue implements Comparator<int[]> {

    @Override
    public int compare(int a[], int b[]) {
        return a[0] - b[0];
    }
}

@SuppressWarnings("unused")
class MaxMinInMinSubarrays3 {

    static int[] maxAndMin(int[] a, int n, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(new SortByValue());
        for (int i = 0; i < k; i++) {
            pq.add(new int[]{a[i], i});
        }
        int maxOfMaxes = pq.peek()[0];
        int minOfMaxes = pq.peek()[0];
        for (int i = 1; i <= n - k; i++) {
            pq.add(new int[]{a[i + k - 1], i + k - 1});
            while (pq.peek()[1] < i) {
                pq.poll();
            }
            int windowMax = pq.peek()[0];
            maxOfMaxes = Math.max(maxOfMaxes, windowMax);
            minOfMaxes = Math.min(minOfMaxes, windowMax);
        }
        return new int[]{maxOfMaxes, minOfMaxes};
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

        if (k <= 0 || k > n) {
            System.out.println("Window size must be between 1 and " + n + ".");
            return;
        }

        int[] result = maxAndMin(a, n, k);
        System.out.println("Max of Min subarrays is: " + result[0]);
        System.out.println("Min of Min subarrays is: " + result[1]);
    }
}
