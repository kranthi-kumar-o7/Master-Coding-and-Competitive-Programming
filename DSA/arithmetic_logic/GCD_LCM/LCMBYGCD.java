
import java.util.*;

class LCMBYGCD {

    static int gcd(int a, int b) {
        while (a > 0 && b > 0) {
            if (a > b) {
                a %= b;
            } else {
                b %= a;
            }
        }
        if (a == 0) {
            return b;
        } else {
            return a;
        }
    }

    static int lcm(int a, int b) {
        System.out.print("lcm(" + a + "," + b + ")\t->\t");
        return (a * b) / gcd(a, b);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            System.out.println(lcm(sc.nextInt(), sc.nextInt()));
        }
    }
}
