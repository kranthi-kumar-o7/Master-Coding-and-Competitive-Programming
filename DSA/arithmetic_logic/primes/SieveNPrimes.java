
import java.util.*;

class SieveNPrimes {

    static void primes(int n) {
        boolean p[] = new boolean[n + 1];

        for (int i = 2; i <= n; i++) {
            p[i] = true;
        }

        for (int i = 2; i * i <= n; i++) {
            if (p[i]) {
                for (int j = i + i; j <= n; j += i) {
                    p[j] = false;
                }
            }
        }
        for (int i = 2; i <= n; i++) {
            if (p[i]) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        primes(n);
    }
}
