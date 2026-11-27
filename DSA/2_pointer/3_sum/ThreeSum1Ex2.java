import java.util.*;
public class ThreeSum1Ex2 {
	public static boolean twosum(int a[],int target)
	{
		Arrays.sort(a);
		for(int i=0; i<a.length-2; i++)
		{
			int l=i+1,r=a.length-1;
			while(l < r)
			{
				int s = a[i] + a[l] + a[r];
				if(s == target)
					return true;
				else if(s < target)
					l++;
				else
					r--;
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
		int target = scanner.nextInt();
		System.out.print(twosum(a,target));
	}
}
