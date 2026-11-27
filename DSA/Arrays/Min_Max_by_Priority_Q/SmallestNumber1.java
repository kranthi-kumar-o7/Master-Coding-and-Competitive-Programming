import java.util.*;
public class SmallestNumber1 {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		int min=99999;
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		for(int i=0; i<n; i++)
		{
			if(a[i] < min)
				min = a[i];
		}
		System.out.println(min);
	}
}
