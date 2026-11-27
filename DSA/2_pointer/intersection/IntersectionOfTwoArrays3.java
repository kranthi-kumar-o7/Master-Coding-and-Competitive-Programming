
import java.util.*;

class IntersectionOfTwoArrays3 {

    public static ArrayList<Integer> interSection(int a[], int m, int b[], int n) {
        ArrayList<Integer> rs = new ArrayList<>();
        int i = 0;
        int j = 0;
        Arrays.sort(a);
        Arrays.sort(b);
        
        while (i < m && j < n) {
            while (i > 0 && i < m && a[i] == a[i - 1]) {
                i++;
            }
            while (j > 0 && j < n && b[j] == b[j - 1]) {
                j++;
            }
            if (i >= m || j >= n) {
                break;
            }
            if (a[i] == b[j]) {
                rs.add(a[i]);
                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }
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
        System.out.println("Inter section of two arrays is : " + interSection(a, n, b, m));

    }
}
