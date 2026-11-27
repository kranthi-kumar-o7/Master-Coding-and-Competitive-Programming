import java.util.*;
class TreeMapEx9
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter array Elements");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		TreeMap<Integer,Integer> tm=new TreeMap<>(Collections.reverseOrder());
		for(int i=0;i<n;i++)
		{
		  if(tm.containsKey(a[i]))
			  tm.put(a[i],tm.get(a[i])+1);
		  else
			  tm.put(a[i],1);
		}
		System.out.println("After Counting frequency");
		for(Map.Entry<Integer,Integer>e:tm.entrySet())
		{
			System.out.println(e.getKey()+"-"+e.getValue());
		}
	}
}
