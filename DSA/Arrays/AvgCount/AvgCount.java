import java.util.*;
public class AvgCount {
	public static void avg(int a[],int n,int x)
	{
		HashMap<Integer,Integer> hm = new HashMap<>(); 
		int c=0;
		int arr[] = new int[n];
		int a2[] = new int[n];
		for(int i=0; i<n; i++) {
			arr[i] = (int) Math.floor((a[i]+x) / 2);
			if(hm.containsKey(a[i]))
				hm.put(a[i], hm.get(a[i]) + 1);
			else
				hm.put(a[i], 1);
		}
		for(int i=0; i<n; i++)
		{
			if(hm.containsKey(arr[i]))
				a2[i] = hm.get(arr[i]);
		}
		for(int i=0; i<a2.length; i++)
			System.out.print(a2[i] + " ");
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter n value: ");
		int n = scanner.nextInt();
		int a[] = new int[n];
		System.out.println("Enter Array Elements: ");
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		int x = scanner.nextInt();
		avg(a,n,x);
	}
}