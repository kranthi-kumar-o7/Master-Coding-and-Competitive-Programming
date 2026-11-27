import java.util.*;
class TreeMapEx5
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of students");
		int n=sc.nextInt();
		TreeMap<String,Double> tm=new TreeMap<>();
		for(int i=1;i<=n;i++)
		{
			System.out.println("Enter Student"+i+" name");
			String name=sc.next();
			System.out.println("Enter Student"+i+" cgpa");
			Double cgpa=sc.nextDouble();
			tm.put(name,cgpa);
		}
		Set<String> s=tm.keySet();
		System.out.println("Student details starts with b");
		System.out.println("Name   CGPA");
		System.out.println("------------");
		for(String x:s)
		{
			if(x.charAt(0)=='b')
			  System.out.println(x+"-"+tm.get(x));
		}
	}
}
