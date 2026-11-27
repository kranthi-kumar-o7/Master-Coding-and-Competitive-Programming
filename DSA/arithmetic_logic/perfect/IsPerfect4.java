
import java.util.*;

class IsPerfect4 {

    static boolean isPerfect(int n) {
        int i = 1;
        while (n > 0) {
            n -= i;
            i += 2;
        }
        return n == 0;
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
