import java.util.*;
class RotateByOneAntiClockWise1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter ArrayList size :");
		int n=sc.nextInt();
		ArrayList<Integer> al=new ArrayList<>();
		System.out.println("Enter ArrayList elements");
		for(int i=0;i<n;i++)
			al.add(sc.nextInt());
		System.out.println("Before Shifting:"+al);
		int f=al.remove(0);
		al.add(n-1,f);
		System.out.print("After Shifitng:"+al);
	}
}