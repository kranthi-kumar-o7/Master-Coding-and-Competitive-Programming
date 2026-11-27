
import java.util.*;

class NFibbOrNot {

    static boolean isPerfect(int n) {
        int n1 = (int) (Math.sqrt(n));

        return n1 * n1 == n;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;

        while (t-- > 0) {
            n = sc.nextInt();
            if (isPerfect(5 * n * n - 4) || isPerfect(5 * n * n + 4)) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
