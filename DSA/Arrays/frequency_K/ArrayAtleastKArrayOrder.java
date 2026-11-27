import java.util.*;

class ArrayAtleastKArrayOrder
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size ");
        int n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("enter value for k ");
        int k=sc.nextInt();
        
        System.out.println("Enter array elments ");
        
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }

        LinkedHashMap<Integer,Integer> hm=new LinkedHashMap<>();

        for(int i=0;i<n;i++)
        {
            if(hm.containsKey(a[i]))
            {
                hm.put(a[i],hm.get(a[i])+1);
            }
            else
            {
                hm.put(a[i],1);
            }
        }

        System.out.print("Array values which has atleast frequency "+k+" :");
        Set<Integer> key=hm.keySet();
        int f=0;
        for(Integer x: key)
        {
            if(hm.get(x)>=k)
            {
                f=1;
                System.out.print(x+" ");
            }
        }
        if(f==0)
        {
            System.out.print("there is no element with frequency "+k);
        }
    }
}