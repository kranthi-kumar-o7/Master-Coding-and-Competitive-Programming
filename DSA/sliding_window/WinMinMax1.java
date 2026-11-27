
import java.util.*;

public class WinMinMax1 {

    public static int[] winMinMax(int a[], int n, int k) {
        int min=Integer.MAX_VALUE;
        int max=0;
        for(int i=0;i<=n-k;i++)
        {
            int s=0;
            for(int j=i;j<i+k;j++)
            {
                s+=a[j];
            }
            if(min>s)
            {
                min=s;
            }
            if(max<s)
            {
                max=s;
            }
        }
        return new int[]{min,max};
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
        for(int i:winMinMax(a, n, x))
        {
            System.out.print(i+" ");
        }
    }
}
