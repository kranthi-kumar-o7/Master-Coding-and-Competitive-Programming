
import java.util.*;

class IsPrime3 {

    static String isPrime(int n) {
        int c = 0;
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                c++;
                if (n / i != i) {
                    c++;
                }
            }
        }
        if (c == 2) {
            return "YES";
        }
        return "NO";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            System.out.println(isPrime(sc.nextInt()));
        }
    }
}
