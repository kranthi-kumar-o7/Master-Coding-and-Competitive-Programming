
import java.util.*;

class Equilibrium2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();

        int a[] = new int[n];
        int sum = 0;

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }

        int lsum = 0;

        for (int i = 0; i < n; i++) {
            sum -= a[i];
            if (lsum == sum) {
                System.out.println("Equilibrium index " + i);
                return;
            }
            lsum += a[i];
        }
        System.out.println("there is no equilibrium -1");
    }
}
