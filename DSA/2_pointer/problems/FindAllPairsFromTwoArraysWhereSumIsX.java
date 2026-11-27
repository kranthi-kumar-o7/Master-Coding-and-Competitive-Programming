import java.util.*;
public class FindAllPairsFromTwoArraysWhereSumIsX 
{
	public static int pairs(int a[], int m, int b[], int n, int x) 
	{
        int i = 0, j = n-1,c=0;
        while (i < m && j >= 0) 
        {
            if (a[i] + b[j] == x) 
            {
                c++;
                i++;
                j--;
            }
            else if (a[i] + b[j] < x)
                i++;
            else
                j--;
        }
        return c;
    }
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int m = s.nextInt();
        int n = s.nextInt();
        int a[] = new int[m];
        int b[] = new int[n];
        for (int i = 0; i < m; i++)
            a[i] = s.nextInt();
        for (int i = 0; i < n; i++)
            b[i] = s.nextInt();
        int x = s.nextInt();
        System.out.println(pairs(a, m, b, n, x));
    }
}
