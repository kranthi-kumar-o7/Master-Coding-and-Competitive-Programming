
import java.util.*;

class Equilibrium1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 1; i < n; i++) {
            int s1 = 0, s2 = 0;

            for (int j = 0; j < i; j++) {
                s1 += a[j];
            }

            for (int j = i + 1; j < n; j++) {
                s2 += a[j];
            }
            if (s1 == s2) {
                System.out.println("Equilibrium index " + i);
                return;
            }
        }
        System.out.println("there is no equilibrium -1");
    }
}
