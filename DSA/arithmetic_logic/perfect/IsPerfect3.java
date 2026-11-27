
import java.util.*;

class IsPerfect3 {

    static boolean isPerfect(int n) {
        int n1 = (int) (Math.floor((Math.sqrt(n))));
        int n2 = (int) (Math.ceil(Math.sqrt(n)));
        return n1 * n2 == n;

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
