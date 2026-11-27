import java.util.Arrays;
import java.util.Scanner;

public class LargestCommonElementsInTwoArrays {
	public static int common(int a[],int m,int b[],int n)
	{
			Arrays.sort(a);
			Arrays.sort(b);
			int i=m-1,j=n-1;
			while(i>=0 && j>=0)
			{
				if(a[i] == b[j])
					return a[i];
				else if(a[i] > b[j])
					i--;
				else
					j--;
			}
		return -1;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int m = scanner.nextInt();
		int n = scanner.nextInt();
		int a[] = new int[m];
		int b[] = new int[n];
		for(int i=0; i<m; i++)
			a[i] = scanner.nextInt();
		for(int i=0; i<n; i++)
			b[i] = scanner.nextInt();
		System.out.print(common(a,m,b,n));
	}
}
