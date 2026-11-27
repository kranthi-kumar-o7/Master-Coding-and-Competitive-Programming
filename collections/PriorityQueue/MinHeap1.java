import java.util.*;
public class MinHeap1 {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		for(int i=0; i<n; i++)
		{
			pq.add(scanner.nextInt());
		}
		Iterator it = pq.iterator();
		while(it.hasNext())
			System.out.println(it.next() + " ");
	}
}
