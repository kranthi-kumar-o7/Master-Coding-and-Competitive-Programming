
import java.util.*;

class SieveLRPrimes {

    static void primes(int l, int r) {
        boolean p[] = new boolean[r + 1];

        for (int i = 2; i <= r; i++) {
            p[i] = true;
        }

        for (int i = 2; i * i <= r; i++) {
            if (p[i]) {
                for (int j = i + i; j <= r; j += i) {
                    p[j] = false;
                }
            }
        }
        for (int i = l; i <= r; i++) {
            if (p[i]) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), r = sc.nextInt();
        primes(l, r);
    }
}
