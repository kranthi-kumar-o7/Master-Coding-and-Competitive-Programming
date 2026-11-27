
import java.util.*;

class FibbUpToN {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n, c = 0, a, b;

        while (t-- > 0) {
            n = sc.nextInt();
            System.out.print("upto " + n + "th fibonacci number -> ");
            if (n == 0) {
                System.out.println(0);
            } else if (n == 1) {
                System.out.print(0 + " " + 1 + " " + 1 + " ");
            } else {
                a = 0;
                b = 1;
                c = 1;
                System.out.print(0 + " ");
                while (c <= n) {
                    System.out.print(c + " ");
                    c = a + b;
                    a = b;
                    b = c;

                }
                System.out.println();
            }
        }
    }
}
