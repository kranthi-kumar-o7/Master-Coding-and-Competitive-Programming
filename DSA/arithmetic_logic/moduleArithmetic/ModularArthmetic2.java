
import java.util.*;

class ModularArthmetic2 {

    static long fact(int n) {
        long f = 1;
        for (int i = 1; i <= n; i++) {
            f = (f * i) % 1000000007;
        }
        return f;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        long f = fact(n);
        System.out.println(n + " Factorial is " + f);
    }
}
