
import java.util.*;

class LRPrimes3 {

    static boolean isPrime(int n) {
        int c = 0;
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                c++;
                if (n / i != i) {
                    c++;
                }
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
