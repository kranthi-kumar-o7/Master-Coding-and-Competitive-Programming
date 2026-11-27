
import java.util.*;

public class Floor2 {

    public static int search(int a[], int n, int x) {
        if (a[0] > x) {
            return -1;
        }
        if (x >= a[n - 1]) {
            return a[n - 1];
        }
        for (int i = 1; i < n; i++) {
            if (a[i] > x) {
                return a[i - 1];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter no.of elements");
        int n = scanner.nextInt();
        int a[] = new int[n];
        System.out.println("enter array elements");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }
        System.out.println("enter x value");
        int x = scanner.nextInt();
        System.out.print(search(a, n, x));
    }
}
