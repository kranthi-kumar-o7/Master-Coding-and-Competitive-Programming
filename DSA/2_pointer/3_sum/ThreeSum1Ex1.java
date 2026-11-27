import java.util.*;
public class ThreeSum1Ex1 {
	public static boolean twosum(int a[],int target)
	{
		for(int i=0; i<a.length-2; i++)
		{
			for(int j=i+1; j<a.length-1; j++)
			{
				for(int k=j+1; k<a.length; k++)
				{
					if(a[i] + a[j] + a[k] == target)
						return true;
				}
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
