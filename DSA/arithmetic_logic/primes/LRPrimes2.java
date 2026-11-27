
import java.util.*;

class LRPrimes2 {

    static boolean isPrime(int n) {
        int c = 1;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                c++;
            }
        }
        return c == 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int r = sc.nextInt();
        for (int i = l; i <= r; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
