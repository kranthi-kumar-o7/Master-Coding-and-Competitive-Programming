import java.util.Arrays;
import java.util.Scanner;
public class MoveAllZerosToRightOfArray {
	public static int[] twosum(int a[],int n)
	{
		int i=0,j=0;
		while(i <n)
		{
			if(a[i] == 0)
				i++;
			else
			{
				a[j] = a[i];
				i++;
				j++;
			}
		}
		for(int p=j; p<n; p++)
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
