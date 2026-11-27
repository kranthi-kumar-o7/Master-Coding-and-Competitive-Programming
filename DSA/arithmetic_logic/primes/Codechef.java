
import java.util.*;

class Codechef {

    static void prime(int l, int n) {
        boolean p[] = new boolean[n + 1];

        for (int i = 2; i <= n; i++) {
            p[i] = true;
        }

        for (int i = 2; i * i <= n; i++) {
            if (p[i]) {
                for (int j = i + i; j <= n; j += i) {
                    p[j] = false;
                }
            }
        }

        for (int i = l; i <= n; i++) {
            if (p[i]) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int l = sc.nextInt(), r = sc.nextInt();
            prime(l, r);
            System.out.println();
        }

    }
}
