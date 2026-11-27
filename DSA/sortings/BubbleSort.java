import java.util.*;

class BubbleSort {

    static void bubbleSort(int a[], int n) {
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = t;
                    swapped = true;
                }
            }
            if (swapped == false) {
                break;
            }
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
        bubbleSort(a, n);
        System.out.print("\nArray after sorting: ");
        for (int val : a) {
            System.out.print(val + " ");
        }
    }
}
