
import java.util.*;

class CircularPrime {

    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2 || n == 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean circularPrime(int n) {
        if (!isPrime(n)) {
            return false;
        }

        int c = 0;
        int t = n;

        while (t > 0) {
            c++;
            t /= 10;
        }
        c--;
        int con = (int) Math.pow(10, c);

        for (int i = 1; i <= c; i++) {
            n = ((n % 10) * con) + (n / 10);
            if (!isPrime(n)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;

        while (t-- > 0) {
            n = sc.nextInt();
            if (circularPrime(n)) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
