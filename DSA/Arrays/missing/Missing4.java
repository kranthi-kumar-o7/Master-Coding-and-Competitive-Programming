
import java.time.chrono.Era;
import java.util.*;

class Missing4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();
        boolean v[] = new boolean[n + 1];

        int a[] = new int[n - 1];

        System.out.println("enter array elements ");
        for (int i = 0; i < n - 1; i++) {
            a[i] = sc.nextInt();
            v[a[i]] = true;
        }
        for (int i = 1; i <= n; i++) {
            if (!v[i]) {
                System.out.println("missing value is " + i);
                return;
            }
        }
    }
}
