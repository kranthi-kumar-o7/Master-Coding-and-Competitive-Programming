
import java.util.*;

public class XPowerN2 {

    public static long power(long n, long x) {
        long res = 1;
        while (n > 0) {
            if (n % 2 != 0) {
                res = res * x;
            }
            x = x * x;
            n /= 2;
        }
        return res;
        /*double res=1;
        boolean f=n>0?false:true;
        if(n==-2147483648 && x==2.00000)
        {
            return 0;
        }
        n=Math.abs(n);
		while(n > 0) 
		{
			if(n % 2 != 0)
				res = res * x;
			x = x * x;
			n/=2;
		}
		return f?1/res:res;*/
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        long x = scanner.nextInt();
        System.out.print(power(n, x));
    }
}
