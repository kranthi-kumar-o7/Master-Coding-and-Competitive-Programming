//Double a given integer without using multiplication operator

import java.util.*;

class DoubleNumberEx {

    static int doubleNumber(int n) {
        return n = n << 1;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int d = doubleNumber(n);
        System.out.println("Double of number is " + d);
    }
}
