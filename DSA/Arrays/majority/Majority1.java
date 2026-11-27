
import java.util.*;

class Majority1 {

    public static int priorityQueue(int a[], int n) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int l = n / 2;

        for (int i = 0; i < n; i++) {
            if (hm.containsKey(a[i])) {
                hm.put(a[i], hm.get(a[i]) + 1);
            } else {
                hm.put(a[i], 1);
            }
        }

        Set<Integer> keys = hm.keySet();

        for (int k : keys) {
            if (hm.get(k) > l) {
                return k;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("enter arrya elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("majority element is: " + priorityQueue(a, n));
    }
}
