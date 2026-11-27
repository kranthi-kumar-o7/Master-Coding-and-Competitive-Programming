
import java.util.*;

class IsPrime5 {

    static String isPrime(int n) {
        if (n <= 1) {
            return "NOS";
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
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
