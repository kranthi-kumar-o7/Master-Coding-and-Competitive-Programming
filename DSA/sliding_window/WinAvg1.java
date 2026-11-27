
import java.util.*;

public class WinAvg1 {

    public static int[] winAvg(int a[], int n, int k) {
        int rs[]=new int[n-k+1];
        int p=0;
        for(int i=0;i<=n-k;i++)
        {
            int s=0;
            for(int j=i;j<i+k;j++)
            {
                s+=a[j];
            }
            rs[p++]=s/k;
        }
        return rs;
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
        for(int i:winAvg(a, n, x))
        {
            System.out.print(i+" ");
        }
    }
}
