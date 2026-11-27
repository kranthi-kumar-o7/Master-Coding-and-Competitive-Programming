package TwoPointerTechnique;
import java.util.Arrays;
import java.util.*;
public class BoatsToSavePeople {
	public static int twosum(int a[],int target)
	{
			Arrays.sort(a);
			int l=0,r=a.length-1,boats = 0;
			while(l <= r)
			{
				int s = a[l] + a[r];
				if(s <= target)
				{
					l++;
					r--;
				}
				else if(s > target)
					r--;
			   boats++;
			}
		return boats;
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
