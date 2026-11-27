import java.util.*;
public class SearchIn2DMatrix2 {
	public static boolean search(int a[][],int m,int n,int x)
	{
		for(int i=0; i<m; i++)
		{
			for(int j=0; j<n; j++)
			{
				if(a[i][j] == x)
					return true;
			}
		}
		return false;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		int m = scanner.nextInt();
		int n = scanner.nextInt();
		int a[][] = new int[m][n];
		for(int i=0; i<m; i++)
			for(int j=0; j<n; j++)
				a[i][j] = scanner.nextInt();
		int x = scanner.nextInt();
		System.out.print(search(a,m,n,x));
	}
}
