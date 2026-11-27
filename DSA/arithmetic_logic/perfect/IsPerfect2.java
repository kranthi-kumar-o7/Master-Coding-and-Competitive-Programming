
import java.util.*;

class IsPerfect2 {

    static boolean isPerfect(int n) {
        int i = 1;

        while (i * i <= n) {
            if (i * i == n) {
                return true;
            }
            i++;
        }
        return false;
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
