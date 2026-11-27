import java.util.*;
class TreeSetEx2
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of cities: ");
		int n=sc.nextInt();
		Set<String> hs=new TreeSet<>(Collections.reverseOrder());
		sc.nextLine();
		for(int i=0;i<n;i++)
		{
			System.out.print("Enter city"+(i+1)+" name: ");
			String cities=sc.nextLine();
			hs.add(cities);
		}
		System.out.println("Cities in HashSet in Descending order");
		System.out.println("------------");
		for(String x:hs)
			System.out.print(x+" ");
	}
}
		
			