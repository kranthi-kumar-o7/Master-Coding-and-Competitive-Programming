
import java.util.*;

class SmallestPrimeFact {

    static int primes(int n) {
        while (n % 2 == 0) {
            return 2;
        }

        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                return i;
            }
        }
        if (n > 1) {
            return n;
        }
        return 1;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;
        while (t-- > 0) {
            n = sc.nextInt();

            System.out.print("smallest prime factor (" + n + ")-> " + primes(n));
            System.out.println();

        }
    }
}
