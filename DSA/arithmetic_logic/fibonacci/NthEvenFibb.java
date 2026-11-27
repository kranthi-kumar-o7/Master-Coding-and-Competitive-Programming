
import java.util.*;

class NthEvenFibb {

    static void nthEvenFib(int n) {

        if (n == 1) {
            System.out.println(2);
        }

        int a = 0;
        int b = 2, c = 2;

        for (int i = 3; i <= n; i++) {
            c = 4 * b + a;
            a = b;
            b = c;
        }

        System.out.println(c);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;

        while (t-- > 0) {
            n = sc.nextInt();
            nthEvenFib(n);
        }

    }
}
