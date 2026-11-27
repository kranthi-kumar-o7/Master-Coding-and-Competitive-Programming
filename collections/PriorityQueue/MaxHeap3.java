import java.util.*;
public class MaxHeap3 {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		PriorityQueue<String> pq = new PriorityQueue<>(Collections.reverseOrder());
		for(int i=0; i<n; i++)
		{
			pq.add(scanner.next());
		}
		Iterator it = pq.iterator();
		while(it.hasNext())
			System.out.println(it.next() + " ");
	}
}
