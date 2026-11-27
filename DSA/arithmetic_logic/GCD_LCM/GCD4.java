
import java.util.*;

class GCD4 {

    static void gcd(int a, int b) {
        System.out.print("gcd(" + a + "," + b + ")\t->\t");
        int i = Math.min(a, b);
        for (; i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                System.out.println(i);
                break;
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            gcd(sc.nextInt(), sc.nextInt());
        }
    }
}
