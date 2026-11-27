import java.util.*;

class SeriesEx1
{
    public static int fib(int n)
    {
        int a = 0;
        int b = 1;
        int c=1;
        if (n == 0 || n == 1) {
                return n;
            } else if (n == 2) {
                return 1;
            } else {
                
                for (int i = 2; i <= n; i++) {
                    c = a + b;
                    a = b;
                    b = c;
                }
               
    }
     return c;
}
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2 || n == 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static int countprime(int n)
    {
        int i=2;
        int val=2;
        while(n>0)
        {
            if(isPrime(i))
            {
                val=i;
                n--;
            }
            i++;
        }
        return val;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        if(n%2!=0)
        {
            System.out.println(fib(n/2));
        }
        else
        {
            System.out.println(countprime(n/2));
        }
    }
}