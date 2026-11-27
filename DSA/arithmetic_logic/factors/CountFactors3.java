
import java.util.*;

class CountFactors3 {

    static void factors(int n) {
        int c = 0;
        System.out.print(n + "\t->\t");

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                c++;
                if (n / i != i) {
                    c++;
                }
            }
        }
        System.out.println(c);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            factors(sc.nextInt());
        }
    }
}
