
import java.util.*;

public class TreeMapEx1 {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];

        System.out.println("enter elements");
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		TreeMap<Integer,Integer> tm = new TreeMap<>();
		for(int i=0; i<n; i++)
		{
			if(tm.containsKey(a[i]))
				tm.put(a[i],tm.get(a[i]) + 1);
			else
				tm.put(a[i],1);
		}
		int max = 0,k=0;
		for(Map.Entry<Integer,Integer> e : tm.entrySet())
		{
			if(e.getValue() > max) {
				max = e.getValue();
				k = e.getKey();
			}
		}
		System.out.println("highest freq but small "+k+" -> "+max);
	}
}