import java.util.Scanner;
public class LastOccurrence2 {
	public static int search(int a[],int n,int x)
	{
		for(int i=n-1; i>=0; i--)
		{
			if(a[i] == x)
				return i;
		}
		return -1;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		int x = scanner.nextInt();
		System.out.print(search(a,n,x));
	}
}
