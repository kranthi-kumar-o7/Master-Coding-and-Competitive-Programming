//using sliding window algorithm with PriorityQueue

import java.util.*;

class SortByValue implements Comparator<int[]> {
    public int compare(int a[], int b[]) {
        return a[0] - b[0];
    }
}

class MinInSubArray3 {

    static int[] minWindow3(int a[], int n, int k) {
        int res[] = new int[n - k + 1];
        int p = 0;
        PriorityQueue< int[]> pq = new PriorityQueue<>(new SortByValue());
        for (int i = 0; i < k; i++) {
            pq.add(new int[]{a[i], i});
        }
        res[p++] = pq.peek()[0];
        for (int i = 1; i <= n - k; i++) {
            pq.add(new int[]{a[i + k - 1], i + k - 1});
            while (pq.peek()[1] < i) {
                pq.poll();
            }
            res[p++] = pq.peek()[0];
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
        int r[] = minWindow3(a, n, k);
        System.out.println("Minimum of each windows is:");
        for (int val : r) {
            System.out.print(val + " ");
        }
    }
}
