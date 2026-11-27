import java.util.Arrays;
import java.util.Scanner;
public class NoOfPairsWhereSumLessThanx {
	public static int pairs(int a[],int x)
	{
		Arrays.sort(a);
		int l=0,r=a.length-1,ans=0;
		while(l < r)
		{
			if(a[l] + a[r] < x) {
				ans += r-l;
				l++;
			}
			else
				r--;
		}
		return ans;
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
		System.out.print(pairs(a,x));
	}
}
