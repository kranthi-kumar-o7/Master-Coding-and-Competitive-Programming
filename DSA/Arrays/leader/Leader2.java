
import java.util.*;

class Leader2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of the array ");
        int n = sc.nextInt();
        int a[] = new int[n];

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        ArrayList<Integer> rs = new ArrayList<>();
        int max = a[n - 1];
        for (int i = n - 1; i >= 0; i--) {
            if (a[i] >= max) {
                rs.add(0, a[i]);
                max = a[i];
            }
        }
        System.out.println("Leaders " + rs);
    }
}
