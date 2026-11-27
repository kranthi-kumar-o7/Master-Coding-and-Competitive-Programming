//Given array of n integers and k, find max among maximum of each subarray of size. Return max using SWA

import java.util.*;

class MaxInMinSubarrays4 {

    static int max(int a[], int n, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int m = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k + 1) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && a[dq.peekLast()] >= a[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            if (i >= k - 1) {
                m = Math.max(m, a[dq.peekFirst()]);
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
        System.out.print("Max of Min subarrays is: " + max(a, n, k));
    }
}
