import java.util.*;
class GCDOfArray
{
    public static int gcd(int a,int b)
    {
        int r;
        while(b>0)
        {
            r=b;
            b=a%b;
            a=r;            
        }
        return a;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of the array");
        int n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("eneter the values");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }

        int gcd=gcd(a[0],a[1]);

        for(int i=2;i<n;i++)
        {
            gcd=gcd(gcd,a[i]);
        }

        System.out.println("gcd of the array is "+gcd);
    }
}