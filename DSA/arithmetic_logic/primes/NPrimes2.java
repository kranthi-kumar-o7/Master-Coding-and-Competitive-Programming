
import java.util.*;

class NPrimes2 {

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
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
