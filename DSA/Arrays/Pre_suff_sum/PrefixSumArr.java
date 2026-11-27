
import java.util.*;

class PrefixSumArr {

    static void PSA(int a[], int n) {
        for (int i = 1; i < n; i++) {
            a[i] = a[i] + a[i - 1];
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements ");
        int n = sc.nextInt();
        int a[] = new int[n];

        System.out.println("Enter array elments ");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        PSA(a, n);
        System.out.print("Prefix sum array : ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
