import java.util.Arrays;
import java.util.Scanner;
public class ReturnFirstOccurrenceAndLastOccurrenceAndFrequency1 {
	public static int[] search(int a[],int n,int x)
	{
		int l=0,h=n-1,res1 = -1,res2 = -1,k=0,p=n-1;
		while(l<=h)
		{
			int m = l + (h-l)/2;
			if(a[m] == x)
			{
				res1 = m;
				h = m-1;
			}
			else if(a[m] > x)
				h = m-1;
			else
				l = m+1;
		}
		while(k<=p)
		{
			int m = k + (p-k)/2;
			if(a[m] == x)
			{
				res2 = m;
				k = m+1;
			}
			else if(a[m] > x)
				p = m-1;
			else
				k = m+1;
		}
		return new int[] {res1,res2,res2-res1+1};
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
		System.out.print(Arrays.toString(search(a,n,x)));
	}
}
