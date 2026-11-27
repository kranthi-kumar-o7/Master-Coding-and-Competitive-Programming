
import java.util.*;

class ModularArthmetic1 {

    static long fibanocci(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        long a = 0, b = 1;
        long c = 0;
        for (int i = 2; i <= n; i++) {
            c = (a + b) % 1000000007;
            a = b;
            b = c;
        }
        return c;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int n = sc.nextInt();
        long fib = fibanocci(n);
        System.out.println(n + "Fibbanoci is" + fib);
    }
}
