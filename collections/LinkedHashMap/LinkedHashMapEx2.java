import java.util.*;
class LinkedHashMapEx2
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		String a[]=new String[n];
		System.out.println("Enter array Elements");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.next();
		}
		LinkedHashMap<String,Integer> lhm=new LinkedHashMap<>();
		for(int i=0;i<n;i++)
		{
		  if(lhm.containsKey(a[i]))
			  lhm.put(a[i],lhm.get(a[i])+1);
		  else
			  lhm.put(a[i],1);
		}
		System.out.println("After Counting frequency");
		for(Map.Entry<String,Integer>e:lhm.entrySet())
		{
			System.out.println(e.getKey()+"-"+e.getValue());
		}
	}
}
