
import java.util.*;

class RotateByKClockWise1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size:");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("enter number of positons to shift: ");
        int k = sc.nextInt();

        int ak[] = new int[k];
        int pos = 0;

        System.out.println("\nBefore Shifting:");
        for (int num : a) {
            System.out.print(num + " ");
        }

        for (int i = n - k; i < n; i++, pos++) {
            ak[pos] = a[i];
        }

        for (int i = n - k - 1; i >= 0; i--) {
            a[i + k] = a[i];
        }

        for (int i = 0; i < k; i++) {
            a[i] = ak[i];
        }

        System.out.println("\nAfter Shifting:");
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}
