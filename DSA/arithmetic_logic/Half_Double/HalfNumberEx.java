//Half a given integer without using division operator

import java.util.*;

class HalfNumberEx {

    static int halfnumber(int n) {
        return n = n >> 1;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int h = halfnumber(n);
        System.out.println("Half of number is " + h);
    }
}
