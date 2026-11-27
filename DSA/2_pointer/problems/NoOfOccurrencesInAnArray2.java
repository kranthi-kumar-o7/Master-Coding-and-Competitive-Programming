import java.util.Arrays;
import java.util.Scanner;
public class NoOfOccurrencesInAnArray2 {
	public static int[] search(int a[],int n)
	{
		int res1=-1,res2=-1;
		for(int i=0; i<n; i++)
		{
			if(a[i] == 1) {
				res1=i;
				break;
			}
		}
		for(int j=n-1; j>=0; j--)
		{
			if(a[j] == 1) {
				res2=j;
				break;
			}
		}
		return new int[] {res1,res2};
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		System.out.print(Arrays.toString(search(a,n)));
	}
}
