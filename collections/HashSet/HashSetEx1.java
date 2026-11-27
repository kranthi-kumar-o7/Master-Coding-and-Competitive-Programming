import java.util.*;
class HashSetEx1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of cities: ");
		int n=sc.nextInt();
		HashSet<String> hs=new HashSet<>();
		sc.nextLine();
		for(int i=0;i<n;i++)
		{
			System.out.print("Enter city"+(i+1)+" name: ");
			String cities=sc.nextLine();
			hs.add(cities);
		}
		System.out.println("Cities in HashSet");
		System.out.println("------------");
		for(String x:hs)
			System.out.print(x+" ");
	}
}
		
			