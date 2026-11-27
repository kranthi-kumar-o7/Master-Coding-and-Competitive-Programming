//Count Distinct elements in each subarray of size k using brute force

import java.util.*;

class CountDistinctElementsInSubarray1 {

    static int[] countElements(int a[], int n, int k) {
        int res[] = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) {
            HashSet<Integer> hs = new HashSet<>();
            for (int j = i; j < i + k; j++) {
                hs.add(a[j]);
            }
            res[i] = hs.size();
        }
        return res;
    }

    public static void main(String args[]) {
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
        System.out.print("No of Distinct elements in Sub array are: ");
        int r[] = countElements(a, n, k);
        for (int val : r) {
            System.out.print(val + " ");
        }
    }
}
