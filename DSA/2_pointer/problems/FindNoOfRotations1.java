import java.util.*;
public class FindNoOfRotations1 {
	public static int rotate(int a[],int n)
	{
		int min = Integer.MAX_VALUE,index=0;
		for(int i=0; i<n; i++)
		{
			if(a[i] < min) {
				min = a[i];
				index = i;
			}	
		}
		return index;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		System.out.print(rotate(a,n));
	}
}
