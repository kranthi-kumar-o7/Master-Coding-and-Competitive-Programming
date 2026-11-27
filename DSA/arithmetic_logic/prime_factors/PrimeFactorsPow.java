
import java.util.*;

class PrimeFactorsPow {

    static void primes(int n) {
        int c = 0;

        while (n % 2 == 0) {
            c++;
            n /= 2;
        }
        if (c != 0) {
            System.out.print(2 + "^(" + c + ") ");
        }

        for (int i = 3; i * i <= n; i += 2) {
            c = 0;
            while (n % i == 0) {
                c++;
                n /= i;
            }
            if (c != 0) {
                System.out.print(i + "^(" + c + ") ");
            }
        }
        if (n > 1) {
            System.out.print(n + "^(" + 1 + ") ");
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;
        while (t-- > 0) {
            n = sc.nextInt();
            System.out.print("primes(" + n + ")-> ");
            primes(n);
            System.out.println();

        }
    }
}
