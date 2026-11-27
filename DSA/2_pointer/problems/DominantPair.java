import java.util.Arrays;
import java.util.Scanner;
public class DominantPair {
    public static int dominant(int a[], int n) 
    {

        int m = n / 2;
        Arrays.sort(a, 0, m);
        Arrays.sort(a, m, n);
        int i = m - 1;
        int j = n - 1;
        int c = 0;
        while (i >= 0 && j >= m) 
        {

            if (a[i] >= 5 * a[j]) 
            {
                c += j - m + 1;
                i--;
            } else
                j--;
        }

        return c;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        System.out.print(dominant(a, n));
    }
}