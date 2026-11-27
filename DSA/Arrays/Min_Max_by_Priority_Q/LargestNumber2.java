import java.util.*;
public class LargestNumber2 {
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		Arrays.sort(a);
		System.out.println(a[n-1]);
	}
}
