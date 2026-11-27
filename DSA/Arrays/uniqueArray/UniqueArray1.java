import java.util.*;
class UniqueArray1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size: ");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.print("Enter array elements: ");
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		HashSet<Integer>hs=new HashSet<>();
		for(int v:a)
		{
			if(hs.contains(v))
			{
			   System.out.print(false);
			   return;
			}
			hs.add(v);
		}
			System.out.print(true);
	}
}