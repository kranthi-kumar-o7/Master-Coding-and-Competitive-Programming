
import java.util.*;

class Missing6 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();
        int v[] = new int[n + 1];

        int a[] = new int[n + 1];

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            v[a[i]]++;
        }
        int m = 0, d = 0;
        for (int i = 1; i <= n; i++) {
            if (v[i] == 0) {
                m = i;
            }
            if (v[i] == 2) {
                d = i;
            }

        }
        System.out.println("duplicate " + d + " missing " + m);
    }
}
