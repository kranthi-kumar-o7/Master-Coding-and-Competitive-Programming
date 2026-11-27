
import java.time.chrono.Era;
import java.util.*;

class Missing3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();
        int v[] = new int[n + 1];

        int a[] = new int[n - 1];

        System.out.println("enter array elements ");
        for (int i = 0; i < n - 1; i++) {
            a[i] = sc.nextInt();
            v[a[i]]++;
        }
        for (int i = 1; i <= n; i++) {
            if (v[i] == 0) {
                System.out.println("missing value is " + i);
                return;
            }
        }
    }
}
