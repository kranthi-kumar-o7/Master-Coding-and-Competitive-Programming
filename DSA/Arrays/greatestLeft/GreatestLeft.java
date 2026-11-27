
import java.util.*;

class GreatestLeft {

    public static ArrayList<Integer> greatestLeft(int[] a, int n) {
        int max = a[0];
        ArrayList<Integer> rs = new ArrayList<>();

        rs.add(a[0]);

        for (int i = 1; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
                rs.add(a[i]);
            }
        }
        return rs;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("count is " + greatestLeft(a, n).size());

    }
}
