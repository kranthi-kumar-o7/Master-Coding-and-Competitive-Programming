
import java.util.*;

class MaxInSubArray4 {

    static int[] maxWindow(int[] a, int n, int k) {
        int[] res = new int[n - k + 1];
        int p = 0;
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!dq.isEmpty() && dq.peekFirst() < i - k + 1) {
                dq.pollFirst();
            }
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);
            if (i >= k - 1) {
                res[p++] = a[dq.peekFirst()];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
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

            int[] r = maxWindow(a, n, k);
            System.out.println("Maximum of each window:");
            for (int val : r) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
