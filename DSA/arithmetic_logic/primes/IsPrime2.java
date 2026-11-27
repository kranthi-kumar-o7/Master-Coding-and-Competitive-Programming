
import java.util.*;

class IsPrime2 {

    static String isPrime(int n) {
        int c = 1;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                c++;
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
