import java.util.ArrayList;
import java.util.Scanner;
public class KClosestValues2 {
	public static ArrayList<Integer> search(int a[],int n,int x,int k)
	{
		ArrayList<Integer> al = new ArrayList<>();
		int i=0;
		int l,h;
		while(i<n)
		{
			if(a[i]==x)
			{
				
			}
		}
		
		return al;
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
		int k = scanner.nextInt();
		System.out.print(search(a,n,x,k));
	}
}
