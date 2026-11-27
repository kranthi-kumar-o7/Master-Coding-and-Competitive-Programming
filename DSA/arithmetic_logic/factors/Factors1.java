
import java.util.*;

class Factors1 {

    static void factors(int n) {
        System.out.print(n + "\t->\t");
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            factors(sc.nextInt());
        }
    }
}
