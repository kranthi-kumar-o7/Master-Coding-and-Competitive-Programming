import java.util.*;
public class KClosestValues1 {
	public static ArrayList<Integer> search(int a[],int n,int x,int k)
	{
		ArrayList<Integer> al = new ArrayList<>();
		int l=0,h=n-1;
		while(h-l>=k)
		{
			int m = l + (h-l)/2;
			if(Math.abs(a[l]-x)<=Math.abs(a[h]-x))
			{
				h=h-1;
			}
			else
			{
				l=l+1;
			}
		}
		for(int i=l;i<=h;i++)
		{
			al.add(a[i]);
		}
		return al;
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
		int k = scanner.nextInt();
		System.out.print(search(a,n,x,k));
	}
}
