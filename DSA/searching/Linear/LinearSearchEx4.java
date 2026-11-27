//linear search  using recurssion to return first occurence of it

import java.util.*;

class LinearSearchEx4 {

    static int linearSearch(int a[], int n, int i, int x) {
        if (i == n) {
            return -1;
        }
        if (a[i] == x) {
            return i;
        } else {
            return linearSearch(a, n, i + 1, x);
        }

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter a element to search: ");
        int x = sc.nextInt();
        System.out.print("Element is present in array at: " + linearSearch(a, n, 0, x));
    }
}
