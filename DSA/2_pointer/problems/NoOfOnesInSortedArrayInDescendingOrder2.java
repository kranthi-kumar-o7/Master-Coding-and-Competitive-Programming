import java.util.Scanner;
public class NoOfOnesInSortedArrayInDescendingOrder2 {
	public static int search(int a[],int n)
	{
		int res=-1;
		for(int i=0; i<n; i++)
		{
			if(a[i] == 0) {
				res=i;
				break;
			}
		}
		if(res != 0)
			return res;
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
		System.out.print(search(a,n));
	}
}
