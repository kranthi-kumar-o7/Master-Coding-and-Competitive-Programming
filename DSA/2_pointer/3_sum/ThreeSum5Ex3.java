import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class ThreeSum5Ex3 {
	public static int[] twosum(int a[])
	{
		for(int i=0; i<a.length-2; i++)
		{
			HashSet<Integer> hs = new HashSet<>();
			for(int j=i+1; j<a.length; j++)
			{
				if(hs.contains(0 - (a[i] + a[j])))
					return new int[] {a[i],a[j],0 - (a[i] + a[j])};
				else
					hs.add(a[j]);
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
