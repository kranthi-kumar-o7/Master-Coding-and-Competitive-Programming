
import java.util.*;

class CountDistinctElementsInSubarray2 {

    static int[] countDistinct(int[] a, int n, int k) {
        int[] res = new int[n - k + 1];
        Map<Integer, Integer> freq = new HashMap<>();

        // first window
        for (int i = 0; i < k; i++) {
            freq.put(a[i], freq.getOrDefault(a[i], 0) + 1);
        }
        res[0] = freq.size();

        // slide the window one step at a time
        for (int i = 1; i <= n - k; i++) {
            int out = a[i - 1];
            int in = a[i + k - 1];
            if (freq.get(out) == 1) {
                freq.remove(out);
            } else {
                freq.put(out, freq.get(out) - 1);
            }

            freq.put(in, freq.getOrDefault(in, 0) + 1);
            res[i] = freq.size();
        }
        return res;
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

        int[] r = countDistinct(a, n, k);
        System.out.print("No of Distinct elements in Sub array are: ");
        for (int val : r) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}
