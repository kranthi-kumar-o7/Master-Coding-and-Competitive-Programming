
import java.util.*;

class LRPrimes4 {

    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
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
