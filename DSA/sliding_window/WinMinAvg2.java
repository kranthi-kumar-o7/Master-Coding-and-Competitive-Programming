
import java.util.*;

public class WinMinAvg2 {

    public static int winMinAvg(int a[], int n, int k) {
        int s = 0;
        for (int i = 0; i < k; i++) {
            s += a[i];
        }
        int min=s/k;
        for (int i = 1; i <= n - k; i++) {
            s =s- a[i - 1]+a[i + k - 1];
            min=s/k<min?s/k:min;
        }
        return min;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter no.of elements");
        int n = scanner.nextInt();
        int a[] = new int[n];
        System.out.println("enter array elements");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }
        System.out.println("enter k value");
        int x = scanner.nextInt();
        System.out.println(winMinAvg(a,n,x));
    }
}
