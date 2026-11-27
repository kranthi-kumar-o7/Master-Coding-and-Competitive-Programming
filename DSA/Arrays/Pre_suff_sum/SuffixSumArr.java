
import java.util.*;

class SuffixSumArr {

    static void SSA(int a[], int n) {
        for (int i = n - 2; i >= 0; i--) {
            a[i] = a[i] + a[i + 1];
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

        SSA(a, n);
        System.out.print("Suffix sum array : ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
