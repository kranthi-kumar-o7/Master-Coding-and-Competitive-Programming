
import java.util.*;

public class WinMaxAvg1 {

    public static int winMaxAvg(int a[], int n, int k) {
        int max=0;
        for(int i=0;i<=n-k;i++)
        {
            int s=0;
            for(int j=i;j<i+k;j++)
            {
                s+=a[j];
            }
            if(max<s/k)
            {
                max=s/k;
            }
        }
        return max;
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
        System.out.println(winMaxAvg(a,n,x));
    }
}
