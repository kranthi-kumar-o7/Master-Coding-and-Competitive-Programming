import java.util.*;
public class EvenOccurences {
	public static ArrayList<Integer> even(int a[],int n)
	{
		ArrayList<Integer> al = new ArrayList<>();
		HashMap<Integer,Integer> hm = new HashMap<>();
		for(int i=0; i<n; i++)
		{
			if(hm.containsKey(a[i]))
				hm.put(a[i],hm.get(a[i]) + 1);
			else
				hm.put(a[i],1);
		}
		Set<Integer> s = hm.keySet();
		for(Integer s1 : s)
		{
			if(hm.get(s1) % 2 == 0)
				al.add(s1);
		}
		if(al.size() == 0)
			al.add(-1);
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
		System.out.println(even(a,n));
	}
}
