import java.util.ArrayList;
import java.util.Scanner;

public class ThreeSum4Ex2 {
	public static ArrayList<ArrayList<Integer>> twosum(int a[],int target)
	{
		ArrayList<ArrayList<Integer>> al = new ArrayList<>();
		for(int i=0; i<a.length-2; i++)
		{
			for(int j=i+1; j<a.length-1; j++)
			{
				for(int k=j+1; k<a.length; k++) {
				if(a[i] + a[j] + a[k] == target)
				{
					ArrayList<Integer> res = new ArrayList<>();
					res.add(a[i]);
					res.add(a[j]);
					res.add(a[k]);
					al.add(res);
				}
				}
			}
		}
		if(al.isEmpty()) {
		ArrayList<Integer> res = new ArrayList<>();
		res.add(-1);
		res.add(-1);
		res.add(-1);
		al.add(res);
		}
		return al;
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
		System.out.println(twosum(a, target));	
	}
}
