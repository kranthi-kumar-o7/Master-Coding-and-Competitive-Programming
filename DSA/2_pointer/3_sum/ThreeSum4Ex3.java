import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
public class ThreeSum4Ex3 {
	public static ArrayList<ArrayList<Integer>> twosum(int a[],int target)
	{
		ArrayList<ArrayList<Integer>> al = new ArrayList<>();
		for(int i=0; i<a.length-2; i++) {
			HashSet<Integer> hs = new HashSet<>();
			for(int j=i+1; j<a.length; j++)
			{
			if(hs.contains(target - (a[i] + a[j]))) {
				ArrayList<Integer> res = new ArrayList<>();
				res.add(a[i]);
				res.add(a[j]);
				res.add(target - (a[i] + a[j]));
				al.add(res);
			}
			hs.add(a[j]);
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
