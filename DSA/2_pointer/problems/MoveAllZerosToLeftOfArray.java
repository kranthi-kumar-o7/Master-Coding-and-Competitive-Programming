import java.util.*;
public class MoveAllZerosToLeftOfArray {
	public static int[] twosum(int a[],int n)
	{
		int i=n-1,j=n-1;
		while(i >=0)
		{
			if(a[i] == 0)
				i--;
			else
			{
				a[j] = a[i];
				i--;
				j--;
			}
		}
		for(int p=0; p<=j; p++)
			a[p] = 0;
		return a;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		System.out.print(Arrays.toString(twosum(a,n)));
	}
}
