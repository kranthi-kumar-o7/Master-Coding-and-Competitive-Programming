
import java.util.*;

class GCD3 {

    static void gcd(int a, int b) {
        int rs = 1;
        System.out.print("gcd(" + a + "," + b + ")\t->\t");
        for (int i = 1; i <= Math.min(a, b); i++) {
            if (a % i == 0 && b % i == 0) {
                rs = i;
            }
        }
        System.out.println(rs);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            gcd(sc.nextInt(), sc.nextInt());
        }
    }
}
