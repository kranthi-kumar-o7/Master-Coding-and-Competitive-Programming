
import java.util.*;

class SumOfNTerms {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n, c = 0, a, b;

        while (t-- > 0) {
            n = sc.nextInt();
            System.out.print("sum upto " + n + "th fibonacci number -> ");
            if (n == 0 || n == 1) {
                System.out.println(n);
            } else if (n == 2) {
                System.out.println(2);
            } else {
                a = 0;
                b = 1;
                for (int i = 2; i <= n + 2; i++) {
                    c = a + b;
                    a = b;
                    b = c;
                }
                System.out.println(c - 1);
            }
        }
    }
}
