
import java.util.*;

class NthOddFibb {

    static void nthOddFib(int n) {
        if (n == 0 || n == 1) {
            System.out.println(n);
        } else if (n == 2) {
            System.out.print(1);
        } else {
            int a = 0;
            int b = 1, c = 1;
            for (int i = 2; i <= n; i++) {
                c = a + b;
                a = b;
                b = c;
            }
            System.out.println(c);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;

        while (t-- > 0) {
            n = sc.nextInt();
            n = (3 * n - 1) / 2;
            nthOddFib(n);
        }

    }
}
