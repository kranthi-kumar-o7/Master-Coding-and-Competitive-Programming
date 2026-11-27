import java.util.*;
import java.util.Scanner;
public class ThreeSum1Ex4 {
	public static boolean twosum(int a[],int target)
	{
		for(int i=0; i<a.length-2; i++)
		{
			HashMap<Integer,Integer> hm = new HashMap<>();
			for(int j=i+1; j<a.length; j++)
			{
				if(hm.containsKey(target - (a[i] + a[j])))
						return true;
				else
					hm.put(a[j],j);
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
