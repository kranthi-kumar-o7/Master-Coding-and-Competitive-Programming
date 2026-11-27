
import java.util.*;

class Missing2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();

        int a[] = new int[n - 1];
        int sum = 0;

        System.out.println("enter array elements ");
        for (int i = 0; i < n - 1; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }
        System.out.println("missing value is " + ((n * (n + 1) / 2) - sum));
    }
}
