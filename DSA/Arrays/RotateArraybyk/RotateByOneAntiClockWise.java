import java.util.*;
class RotateByOneAntiClockWise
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
		int f=a[0];
		for(int i=0;i<n-1;i++)
			a[i]=a[i+1];
		a[n-1]=f;
		System.out.println("\nAfter Shifting:");
		for(int num:a)
			System.out.print(num+" ");
	}
}
		