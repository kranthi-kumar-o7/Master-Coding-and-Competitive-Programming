//your given a sorted array of integers now find and return squares of that array in sorted order 
//using brute force

import java.util.*;

class SortedArrayCreation1 {

    static int[] square(int n, int a[]) {
        for (int i = 0; i < n; i++) {
            a[i] = a[i] * a[i];
        }
        Arrays.sort(a);
        return a;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        int sq[] = new int[n];
        System.out.print("Enter array Elements in sorted order: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Squares array in sorted order are: ");
        sq = square(n, a);
        for (int val : sq) {
            System.out.print(val + " ");
        }
    }
}
