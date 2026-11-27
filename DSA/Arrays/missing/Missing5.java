
import java.util.*;

class Missing5 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();

        int a[] = new int[n];
        int sum = 0;

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 1; i <= n; i++) {
            hm.put(i, 0);
        }

        for (int i = 0; i < n; i++) {
            hm.put(a[i], hm.get(a[i]) + 1);
        }
        int d = 0, m = 0;
        for (int i = 1; i <= n; i++) {
            if (hm.get(i) == 0) {
                m = i;
            }
            if (hm.get(i) == 2) {
                d = i;
            }
        }

        System.out.println("duplicate " + d + " missing " + m);
    }
}
