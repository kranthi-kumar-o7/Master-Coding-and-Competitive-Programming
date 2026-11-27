
import java.util.*;

class IsPerfect1 {

    static boolean isPerfect(int n) {
        int n1 = (int) (Math.sqrt(n));

        return n1 * n1 == n;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(), n;

        while (t-- > 0) {
            n = sc.nextInt();
            if (isPerfect(n)) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
