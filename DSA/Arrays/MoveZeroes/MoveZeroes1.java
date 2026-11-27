
import java.util.*;

class MoveZeroes1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value for n ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int b[] = new int[n];
        int pos = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] > 0) {
                b[pos] = a[i];
                pos++;
            }
        }

        for (int i = pos; i < n; i++) {
            b[i] = 0;
        }

        System.out.println("after shifting zeroes ");
        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }

    }
}
