import java.util.*;
class LinkedHashMapEx3
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array");
		int n=sc.nextInt();
        String d;
        String na;
		System.out.println("Enter departement and name of the hod");
		LinkedHashMap<String,String> lhm=new LinkedHashMap<>();
		for(int i=0;i<n;i++)
		{
		  d=sc.next();
          na=sc.next();
          lhm.put(d,na);
		}
		System.out.println("Dept\tname");
		for(Map.Entry<String,String>e:lhm.entrySet())
		{
			System.out.println(e.getKey()+"\t"+e.getValue());
		}
	}
}
