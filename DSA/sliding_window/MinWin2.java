
import java.util.*;

public class MinWin2 {

    public static int[] winMin(int a[], int n, int k) {
        int[] res = new int[n - k + 1];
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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter no.of elements");
        int n = scanner.nextInt();
        int a[] = new int[n];
        System.out.println("enter array elements");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }
        System.out.println("enter k value");
        int x = scanner.nextInt();
        for (int i : winMin(a, n, x)) {
            System.out.print(i + " ");
        }
    }
}
