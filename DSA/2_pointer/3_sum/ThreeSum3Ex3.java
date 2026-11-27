import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
public class ThreeSum3Ex3 {
	public static int[] twosum(int a[],int target)
	{
		for(int i=0; i<a.length-2; i++)
		{
			HashMap<Integer,Integer> hm = new HashMap<>();
			for(int j=i+1; j<a.length; j++)
			{
				if(hm.containsKey(target - (a[i] + a[j])))
					return new int[] {i,j,hm.get(target - (a[i] + a[j]))};
				else
					hm.put(a[j],j);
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
		int target = scanner.nextInt();
		System.out.print(Arrays.toString(twosum(a,target)));
	}
}
