
import java.util.*;

class MoveZeroes2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int pos = 0;
        int i = 0;

        while (i < n && pos < n) {
            //System.out.println(i + " ======= " + pos);
            while (i < n && pos < n && a[pos] > 0) {
                pos++;
                i++;
            }

            while (i < n && a[i] == 0) {
                i++;
            }
            //System.out.println(i + " " + pos);
            if (i < n && pos < n && i != pos) {
                a[i] = a[i] + a[pos];
                a[pos] = a[i] - a[pos];
                a[i] = a[i] - a[pos];
                pos++;
                i++;
            }
        }
        System.out.println("after shifting zeroes ");
        for (int j = 0; j < n; j++) {
            System.out.print(a[j] + " ");
        }
    }
}
