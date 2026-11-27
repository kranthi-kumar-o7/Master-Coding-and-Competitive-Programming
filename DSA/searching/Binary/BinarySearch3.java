import java.util.*;
public class BinarySearch3 {
	public static boolean search(int a[],int l,int h,int x)
	{
		if(l > h)
			return false;
			int m = l + (h-l)/2;
			if(a[m] == x)
				return true;
			else if(a[m] > x)
				return search(a,l,m-1,x);
			else
				return search(a,m+1,h,x);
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
