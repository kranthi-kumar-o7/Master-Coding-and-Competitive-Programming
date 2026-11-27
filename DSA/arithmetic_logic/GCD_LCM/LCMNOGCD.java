
import java.util.*;

class LCMNOGCD {

    static void lcm(int a, int b) {
        System.out.print("lcm(" + a + "," + b + ")\t->\t");
        int x = Math.min(a, b);
        int y = Math.max(a, b);

        for (int i = y;; i += y) {
            if (i % x == 0) {
                System.out.println(i);
                return;
            }
        }

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            lcm(sc.nextInt(), sc.nextInt());
        }
    }
}
