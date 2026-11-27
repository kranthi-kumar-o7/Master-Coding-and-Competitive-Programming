import java.util.*;
class HashMapEx1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of students");
		int n=sc.nextInt();
		HashMap<String,Double> hm=new HashMap<>();
		for(int i=1;i<=n;i++)
		{
			System.out.println("Enter Student"+i+" name");
			String name=sc.next();
			System.out.println("Enter Student"+i+" cgpa");
			Double cgpa=sc.nextDouble();
			hm.put(name,cgpa);
		}
		Set<String> s=hm.keySet();
		System.out.println("Name   CGPA");
		System.out.println("------------");
		for(String x:s)
		{
			System.out.println(x+"-"+hm.get(x));
		}
	}
}
