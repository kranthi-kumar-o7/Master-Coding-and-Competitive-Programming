//given a sorted array of elements. remove duplicates from array with inplace

import java.util.*;

class RemoveDuplicates1 {

    static int removeDuplicates(int n, int a[]) {
        int j = 0;
        for (int i = 0; i < n - 1; i++) {
            if (a[i] != a[i + 1]) {
                a[j] = a[i];
                j++;
            }
        }
        a[j] = a[n - 1];
        j++;
        return j;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter array elements in sorted order: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int k = removeDuplicates(n, a);
        System.out.print("After removing duplicates: ");
        for (int i = 0; i < k; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
