
import java.util.*;

public class MinWin1 {

    public static int[] winMax(int a[], int n, int k) {
        int []res=new int[n-k+1];
        int p=0;
        for(int i=0;i<=n-k;i++)
        {
            int min=Integer.MIN_VALUE;
            for(int j=i;j<i+k;j++)
            {
                if(a[j]>min)
                {
                    min=a[j];
                }
            }
            res[p++]=min;
        }
        return res;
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
        for(int i:winMax(a, n, x))
        {
            System.out.print(i+" ");
        }
    }
}
