//using sliding window algorithm with TreeMap

import java.util.*;

class MinInSubArray2 {

    static int[] minWindow2(int a[], int n, int k) {
        int res[] = new int[n - k + 1];
        int p = 0;
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int i = 0; i < k; i++) {
            tm.put(a[i], i);
        }
        res[p++] = tm.firstKey();
        for (int i = 1; i <= n - k; i++) {
            tm.remove(a[i - 1]);
            tm.put(a[i + k - 1], i + k - 1);
            res[p++] = tm.firstKey();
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
        int r[] = minWindow2(a, n, k);
        System.out.println("Minimum of windows is:");
        for (int val : r) {
            System.out.print(val + " ");
        }
    }
}
