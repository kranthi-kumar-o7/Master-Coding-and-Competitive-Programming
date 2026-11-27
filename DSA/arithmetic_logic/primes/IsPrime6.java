
import java.util.*;

class IsPrime6 {

    static String isPrime(int n) {
        if (n <= 1) {
            return "NO";
        }
        if (n == 2 || n == 3) {
            return "YES";
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return "NO";
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return "NO";
            }
        }
        return "YES";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            System.out.println(isPrime(sc.nextInt()));
        }
    }
}
