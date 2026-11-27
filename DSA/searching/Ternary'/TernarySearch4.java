import java.util.*;
public class TernarySearch4 {
	public static boolean search(int a[],int l,int h,int x)
	{
		if(l > h)
			return false;
			int m1 = l + (h-l)/2;
			int m2 = h - (h-l)/2;
			if(a[m1] == x)
				return true;
			else if(a[m2] == x)
				return true;
			else if(a[m1] > x)
				return search(a,l,m1-1,x);
			else if(a[m1] < x)
				return search(a,m2+1,h,x);
			else
				return search(a,m2+1,m2-1,x);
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
		System.out.print(search(a,0,n-1,x));
	}
}
