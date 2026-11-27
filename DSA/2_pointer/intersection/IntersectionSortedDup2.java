
import java.util.*;

class IntersectionSortedDup2 {

    public static ArrayList<Integer> intersection(int a[], int n, int b[], int m) {
        ArrayList<Integer> res = new ArrayList<>();
        HashSet<Integer> hs = new HashSet<>();
        for (int val : a) {
            hs.add(val);
        }
        for (int i = 0; i < m; i++) {
            if (hs.contains(b[i]) && !res.contains(b[i])) {
                res.add(b[i]);
            }
        }
        return res;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st array size: ");
        int n = sc.nextInt();
        System.out.print("Enter 2nd array size: ");
        int m = sc.nextInt();
        int a[] = new int[n];
        int b[] = new int[m];
        System.out.println("Enter 1st array elements sorted order: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter 2nd array elements sorted order: ");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        System.out.println("Intersection of two arrays is : " + intersection(a, n, b, m));

    }
}
