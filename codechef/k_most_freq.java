import java.lang.*;
import java.util.*;

class k_most_freq
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		HashMap<Integer,Integer> hm=new HashMap<>();
		for(int i=0;i<n;i++)
		{
		    int x=sc.nextInt();
		    hm.put(x,hm.getOrDefault(x,0)+1);
		}
		int k=sc.nextInt();
		int rs[]=new int[k];
		TreeMap<Integer,ArrayList<Integer>> tm=new TreeMap<>(Collections.reverseOrder());
		Set<Integer> s=hm.keySet();
		//System.out.println(tm);
		for(int key:s)
		{
		   //tm.put(hm.get(key),tm.get(key).add(key));
		   
		   tm.put(hm.get(key),new ArrayList<Integer>());
		   //System.out.println(tm.get(hm.get(key))+" "+key);
		}
		for(int key:s)
		{
		    //System.out.println(tm.get(hm.get(key))+" "+key);
		    tm.get(hm.get(key)).add(key);
		}
		Set<Integer> ts=tm.keySet();
		int i=0;
		System.out.println(hm);
		for(int key:ts)
		{
		    
		    int size=tm.get(key).size();
		    boolean f=false;
		    for(int x=0;x<size;x++)
		    {
		        if(i==k)
		        {
		            f=true;
		            break;
		        }
		        rs[i]=tm.get(key).get(x);
		        i++;
		    }
		    if(f)
		    {
		        break;
		    }
		} 
		for(int j=0;j<k;j++)
    		System.out.print(rs[j]+" ");
	}
}
