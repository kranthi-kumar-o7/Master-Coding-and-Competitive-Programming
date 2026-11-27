
import java.util.*;

class PrimeFactors2 {

    static void findPrimeFactors(int n) {
        System.out.print("prime factors of " + n + " are -> ");
        while (n % 2 == 0) {
            System.out.print(2 + " ");
            n /= 2;
        }
        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n /= i;
            }
        }

        if (n > 0) {
            System.out.print(n);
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
