import java.util.*;
public class HeapSort2 {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		for(int i=0; i<n; i++)
			pq.add(scanner.nextInt());
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = pq.poll();
		for(int i=0; i<a.length; i++)
			System.out.print(a[i] + " ");
	}
}
