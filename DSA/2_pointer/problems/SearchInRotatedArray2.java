import java.util.Scanner;
public class SearchInRotatedArray2 {
	public static boolean search(int a[],int n,int x)
	{
		int l=0,h=n-1;
		while(l<=h)
		{
			int m = l + (h-l)/2;
			if(a[m] == x)
				return true;
			else if(a[l] <= a[m])
			{
				if(a[l] <= x && a[m] >= x)
					h = m-1;
				else
					l = m+1;
			}
			else
			{
				if(a[m] <= x && a[h] >= x)
					l = m+1;
				else
					h = m-1;
			}
		}
		return false;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		int x = scanner.nextInt();
		System.out.print(search(a,n,x));
	}
}
