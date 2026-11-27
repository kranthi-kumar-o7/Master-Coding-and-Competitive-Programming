import java.util.*;
class CoPrimes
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
        System.out.println("enter two number ");
        
        int a=sc.nextInt();
        int b=sc.nextInt();

        System.out.println(gcd(a,b)==1?"yes":"no");
    }
}