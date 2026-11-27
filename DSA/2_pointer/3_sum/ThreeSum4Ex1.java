import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
public class ThreeSum4Ex1 {
	public static ArrayList<ArrayList<Integer>> twosum(int a[],int target)
	{
		ArrayList<ArrayList<Integer>> al = new ArrayList<>();
		Arrays.sort(a);
		for(int i=0; i<a.length-2; i++) {
		int l=i+1,r=a.length-1;
		while(l < r)
		{
			int sum = a[i] + a[l] + a[r];
			if(sum == target)
			{
				ArrayList<Integer> res = new ArrayList<>();
				res.add(a[i]);
				res.add(a[l]);
				res.add(a[r]);
				al.add(res);
				l++;
				r--;
			}
			else if(sum < target)
				l++;
			else
				r--;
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
		System.out.print(twosum(a,target));
	}
}
