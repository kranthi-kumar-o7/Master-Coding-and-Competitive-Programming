//Given array of n integers and k, find max among maximum of each subarray of size. Return max using bruteforce

import java.util.*;

class MaxInMaxSubarrays1 {

    static int max(int a[], int n, int k) {
        int m = 0;
        for (int i = 0; i <= n - k; i++) {
            m = a[0];
            for (int j = i; j < i + k; j++) {
                if (a[j] > m) {
                    m = a[j];
                }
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
