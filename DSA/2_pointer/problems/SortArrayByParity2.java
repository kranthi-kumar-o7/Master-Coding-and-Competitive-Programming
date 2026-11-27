import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class SortArrayByParity2 {
	public static int[] sort(int a[],int n)
	{
		for(int i=0,j=n-1; i<j;)
		{
			if(a[i] % 2 != 0 && a[j] % 2 ==0)
			{
				int t = a[i];
				a[i] = a[j];
				a[j] = t;
				i++;
				j--;
			}
			if(a[i] % 2 == 0)
				i++;
			if(a[j] % 2 != 0)
				j--;
		}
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
		System.out.print(Arrays.toString(sort(a,n)));
	}
}
