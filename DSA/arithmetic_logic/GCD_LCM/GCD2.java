
import java.util.*;

class GCD2 {

    static void gcd(int a, int b) {
        System.out.print("gcd(" + a + "," + b + ")\t->\t");
        while (a > 0 && b > 0) {
            if (a > b) {
                a -= b;
            } else {
                b -= a;
            }
        }
        if (a == 0) {
            System.out.println(b);
        } else {
            System.out.println(a);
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
