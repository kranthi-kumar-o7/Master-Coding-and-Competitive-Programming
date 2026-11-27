import java.util.*;
class HashMapEx3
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
		HashMap<Integer,Integer> hm=new HashMap<>();
		for(int i=0;i<n;i++)
		{
		  if(hm.containsKey(a[i]))
			  hm.put(a[i],hm.get(a[i])+1);
		  else
			  hm.put(a[i],1);
		}
		System.out.println("After Counting frequency");
		for(Map.Entry<Integer,Integer>e:hm.entrySet())
		{
			System.out.println(e.getKey()+"-"+e.getValue());
		}
	}
}
