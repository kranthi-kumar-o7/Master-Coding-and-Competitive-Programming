import java.util.*;
class RotateByOneClockWise
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size:");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.print("Enter array elements:");
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		System.out.println("Before Shifting:");
		for(int num:a)
			System.out.print(num+" ");
		int l=a[n-1];
		for(int i=n-1;i>0;i--)
			a[i]=a[i-1];
		a[0]=l;
		System.out.println("\nAfter Shifting:");
		for(int num:a)
			System.out.print(num+" ");
	}
}
		