
import java.util.*;

class UnionSortedDuplicate1 {

    public static ArrayList<Integer> union(int a[], int n, int b[], int m) {
        ArrayList<Integer> rs = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!rs.contains(a[i])) {
                rs.add(a[i]);
            }
        }
        for (int j = 0; j < m; j++) {
            if (!rs.contains(b[j])) {
                rs.add(b[j]);
            }
        }
        Collections.sort(rs);
        return rs;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st array size: ");
        int n = sc.nextInt();
        System.out.print("Enter 2nd array size: ");
        int m = sc.nextInt();
        int a[] = new int[n];
        int b[] = new int[m];
        System.out.println("Enter 1st array elements in sorted order: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter 2nd array elements in sorted order: ");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        System.out.println("Union of two arrays is : " + union(a, n, b, m));

    }
}
