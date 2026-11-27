
import java.util.*;

class LargestPrimeFact {

    static int primes(int n) {
        int l = 1;
        while (n % 2 == 0) {
            l = 2;
            n /= 2;
        }

        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                l = i;
                n /= i;
            }
        }
        if (n > 1) {
            l = n;
        }
        return l;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;
        while (t-- > 0) {
            n = sc.nextInt();

            System.out.print("lrgest prime factor (" + n + ")-> " + primes(n));
            System.out.println();

        }
    }
}
