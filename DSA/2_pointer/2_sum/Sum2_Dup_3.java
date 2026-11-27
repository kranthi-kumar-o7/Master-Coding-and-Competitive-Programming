import java.util.*;
class Sum2_Dup_3
{
    static int countPairs(int a[],int n,int t)
    {
        int c=0;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int x=t-a[i];
            if(hm.containsKey(x))
            {
                c+=hm.get(x);
            }
            hm.put(a[i],hm.getOrDefault(a[i],0)+1);
        }
        return c;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of the array");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("enter array values ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("enter target value ");
        int t = sc.nextInt();
        System.out.println(countPairs(a,n,t));
    }
}