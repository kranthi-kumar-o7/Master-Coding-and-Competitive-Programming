
import java.util.*;

class InsertionSort {

    static void insertionSort(int a[], int n) {
        for (int i = 1; i < n; i++) {
            int j = i - 1;
            int x = a[i];
            while (j >= 0 && a[j] >= x) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = x;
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
        System.out.print("Array before sorting: ");
        for (int val : a) {
            System.out.print(val + " ");
        }
        insertionSort(a, n);
        System.out.print("\nArray after sorting: ");
        for (int val : a) {
            System.out.print(val + " ");
        }
    }
}
