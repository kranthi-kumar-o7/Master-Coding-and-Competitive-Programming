//Given array of n integers and k, find max among maximum of each subarray of size. Return max using SWA

import java.util.*;

class SortByValue implements Comparator<int[]> {
    public int compare(int a[], int b[]) {
        return b[0] - a[0];
    }
}

@SuppressWarnings("unused")
class MaxInMaxSubarrays3 {

    static int max(int a[], int n, int k) {
        PriorityQueue< int[]> pq = new PriorityQueue<>(new SortByValue());
        for (int i = 0; i < k; i++) {
            pq.add(new int[]{a[i], i});
        }
        int m = pq.peek()[0];
        for (int i = 1; i <= n - k; i++) {
            pq.add(new int[]{a[i + k - 1], i + k - 1});
            while (pq.peek()[1] < i) {
                pq.poll();
            }
            if (pq.peek()[0] > m) {
                m = pq.peek()[0];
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
