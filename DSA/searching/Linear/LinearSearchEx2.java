//linear search  using iteration return first occurence of it

import java.util.*;

class LinearSearchEx2 {

    static int linearSearch(int a[], int n, int x) {
        int i = 0;
        while (i < n) {
            if (a[i] == x) {
                return i;
            }
            i++;
        }
        return -1;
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
        System.out.print("Element is present at array in : " + linearSearch(a, n, x));
    }
}
