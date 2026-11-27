import java.util.Arrays;
import java.util.Scanner;

public class ThreeSum5Ex2 {
	public static int[] twosum(int a[])
	{
		Arrays.sort(a);
		for(int i=0; i<a.length-2; i++)
		{
			int l=i+1,r=a.length-1;
			while(l < r)
			{
				int s = a[i] + a[l] + a[r];
				if(s == 0)
					return new int[] {a[i],a[l],a[r]};
				else if(s < 0)
					l++;
				else
					r--;
			}
		}
		return new int[] {-1,-1,-1};
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		System.out.print(Arrays.toString(twosum(a)));
	}
}
