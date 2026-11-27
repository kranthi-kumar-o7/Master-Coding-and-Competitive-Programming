import java.util.*;

class UniquePrimeFactors
{
    static ArrayList<Integer> primes(int n)
    {
        ArrayList<Integer> res=new ArrayList<>();

        int c=0;

        while(n%2==0)
        {
            c++;
            if(c==1)
            {
                res.add(2);
            }
            n/=2;
        }
        for (int i=3;i*i<=n;i+=2)
        {
            c=0;
            while(n%i==0)
            {
                c++;
                if(c==1)
                {
                    res.add(i);
                }
                n/=i;
            }
        }
        if(n>1)
        {
            res.add(n);
        }
        return res;
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt(),n;
        while(t-- > 0)
        {
            n=sc.nextInt();
            ArrayList<Integer> res=primes(n);

            System.out.print("primes("+n+")->");
            for(int v:res)
            {
                System.out.print(v+" ");
            }
            System.out.println();
                       
        }
    }
}