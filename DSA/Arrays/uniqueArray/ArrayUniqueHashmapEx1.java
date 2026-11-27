import java.util.*;
public class ArrayUniqueHashmapEx1
{
    static void frequency(int a[])
    {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<a.length;i++)
        {
            if(hm.containsKey(a[i]))
                hm.put(a[i],hm.get(a[i])+1);
            else
                hm.put(a[i],1);
        }
        Set<Integer> s = hm.keySet();
        for(Integer x : s)
        {
           if(hm.get(x)!=1)
           {
             System.out.println("Given array contains duplicate Elelments");
             return ;
           }
        }
        System.out.println("Given array contains Unique elements");
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        for(int i=0;i<n;i++)
            a[i] = sc.nextInt();
        frequency(a);
    }
}
