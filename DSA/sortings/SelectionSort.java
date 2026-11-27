import java.util.*;

class SelectionSort {

    static void selectionSort(int a[], int n) {
        for (int i = 0; i < n - 1; i++) {
            int pos = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[pos]) {
                    pos = j;
                }
            }
            int t = a[i];
            a[i] = a[pos];
            a[pos] = t;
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
        selectionSort(a, n);
        System.out.print("\nArray after sorting: ");
        for (int val : a) {
            System.out.print(val + " ");
        }
    }
}
