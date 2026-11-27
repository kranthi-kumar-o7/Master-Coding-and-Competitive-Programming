import java.util.Arrays;
import java.util.Scanner;
public class ThreeSum3Ex1 {
	public static int[] twosum(int a[],int target)
	{
		for(int i=0; i<a.length-2; i++)
		{
			for(int j=i+1; j<a.length-1; j++)
			{
				for(int k=j+1; k<a.length; k++)
				{
					if(a[i] + a[j] + a[k] == target)
						return new int[] {i,j,k};
				}
			}
		}
		return new int[]{-1,-1,-1};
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
