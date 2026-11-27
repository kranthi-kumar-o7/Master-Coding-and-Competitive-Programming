
import java.util.*;

class CountFactors1 {

    static void factors(int n) {
        int c = 0;
        System.out.print(n + "\t->\t");

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                c++;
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
