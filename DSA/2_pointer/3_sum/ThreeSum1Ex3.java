import java.util.Arrays;
import java.util.*;
public class ThreeSum1Ex3 {
	public static boolean twosum(int a[],int target)
	{
		for(int i=0; i<a.length-2; i++)
		{
			HashSet<Integer> hs = new HashSet<>();
			for(int j=i+1; j<a.length; j++)
			{
				if(hs.contains(target - (a[i] + a[j])))
						return true;
				else
					hs.add(a[j]);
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
