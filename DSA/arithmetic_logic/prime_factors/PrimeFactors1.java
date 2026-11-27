
import java.util.*;

class PrimeFactors1 {

    static void findPrimeFactors(int n) {
        System.out.print("prime factors of " + n + " are -> ");
        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n /= i;
            }
        }
        System.out.println();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            findPrimeFactors(sc.nextInt());
        }
    }
}
