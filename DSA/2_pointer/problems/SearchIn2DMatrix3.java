import java.util.Scanner;
public class SearchIn2DMatrix3 
{
    public static boolean search(int[][] a, int m, int n, int x) 
    {
        int l = 0;
        int h = m * n - 1;
        while (l <= h) 
        {
            int mid = l + (h - l) / 2;
            int r = mid / n;
            int c = mid % n;
            if (a[r][c] == x)
                return true;
            if (a[r][c] < x)
                l = mid + 1;
            else
                h = mid - 1;
        }
        return false;
    }
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int n = scanner.nextInt();
        int a[][] = new int[m][n];
        for(int i = 0; i < m; i++)
            for(int j = 0; j < n; j++)
                a[i][j] = scanner.nextInt();
        int x = scanner.nextInt();
        System.out.print(search(a, m, n, x));
    }
}