import java.util.*;
public class SearchIn2DMatrix1 {
	public static boolean search(int a[],int l,int h,int x)
	{
		while(l<=h)
		{
			int m = l + (h-l)/2;
			if(a[m] == x)
				return true;
			else if(a[m] > x)
				h = m-1;
			else
				l = m+1;
		}
		return false;
	}
	public static boolean binarySearch(int a[][],int m,int n,int x)
	{
		for(int i=0; i<m; i++)
		{
			boolean f = search(a[i],0,n-1,x);
			if(f)
				return true;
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
		System.out.print(binarySearch(a,m,n,x));
	}
}
