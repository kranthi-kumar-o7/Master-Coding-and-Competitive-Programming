import java.util.*;
class TreeMapEx3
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
		Map.Entry<String,Double> e=tm.firstEntry();
		System.out.println("First Student with lowest Aplhabetic value");
		System.out.println("Name   CGPA");
		System.out.println(e.getKey()+"-"+e.getValue());
	}
}
