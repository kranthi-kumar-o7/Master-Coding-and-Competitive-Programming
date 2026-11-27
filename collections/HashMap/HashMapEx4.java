import java.util.*;

public class HashMapEx4 {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
        System.out.println("enter elements");
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		HashMap<Integer,Integer> hm = new HashMap<>();

		for(int i=0; i<n; i++)
		{
			if(hm.containsKey(a[i]))
				hm.put(a[i],hm.get(a[i]) + 1);
			else
				hm.put(a[i],1);
		}
		int max = 0,k=0;
		for(Map.Entry<Integer,Integer> e : hm.entrySet())
		{
			if(e.getValue() > max) {
				max = e.getValue();
				k = e.getKey();
			}
		}
		System.out.println("highest frq "+k+" - > "+max);
	}
}