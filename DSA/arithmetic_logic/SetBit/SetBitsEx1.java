
import java.util.*;

class SetBitsEx1 {

    static int setBits(int n) {
        int c = 0;
        while (n > 0) {
            if (n % 2 == 1) {
                c++;
            }
            n = n / 2;
        }
        return c;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int bits = setBits(n);
        System.out.println("No of set bits " + bits);
    }
}
