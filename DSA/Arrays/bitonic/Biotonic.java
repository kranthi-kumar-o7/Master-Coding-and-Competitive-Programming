import java.util.*;
public class Biotonic {
	public static boolean bio(int a[],int n)
	{
		int f=0;
		for(int i=1; i<n; i++)
		{
			if(f==0 && a[i]==a[i-1] && i!=1)
			{
				f=1;
			}
			else if(f==1 && a[i]<a[i-1])
			{
				f=2;
			}
			else if(f==0 && a[i]<a[i-1])
			{
				f=2;
			}
			if((a[i]>a[i-1] && f==1) || (f==0 && a[i]<=a[i-1]) || (f==2 && a[i]>=a[i-1]))
			{
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter n value: ");
		int n = scanner.nextInt();
		int a[] = new int[n];
		System.out.println("Enter Array Elements: ");
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		if(bio(a,n))
			System.out.println("Yes");
		else
			System.out.println("No");
	}
}
