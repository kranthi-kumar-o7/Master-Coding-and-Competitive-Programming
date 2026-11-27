import java.util.*;
public class TernarySearch2 {
	public static int search(int a[],int n,int x)
	{
		int l=0,h=n-1;
		while(l<=h)
		{
			int m1 = l + (h-l)/2;
			int m2 = h - (h-l)/2;
			if(a[m1] == x)
				return m1;
			else if(a[m2] == x)
				return m2;
			else if(a[m1] > x)
				h = m1-1;
			else if(a[m1] < x)
				l = m2+1;
			else
			{
				l = m1+1;
				h = m2-1;
			}
		}
		return -1;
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
