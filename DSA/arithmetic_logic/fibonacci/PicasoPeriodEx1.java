
import java.util.*;

class PicasoPeriodEx1 {

    static int nthDigit(int n) {
        int f[] = new int[60];
        f[0] = 0;
        f[1] = 1;
        for (int i = 2; i < 60; i++) {
            f[i] = (f[i - 1] + f[i - 2]) % 10;
        }
        return f[n % 60];
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int n = sc.nextInt();
        long dig = nthDigit(n);
        System.out.println(n + " Fibbanoci digit is " + dig);
    }
}
