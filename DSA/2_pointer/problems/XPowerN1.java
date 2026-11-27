import java.util.*;
public class XPowerN1 {
	public static long power(long n,long x)
	{
		long res=1;
		for(long i=0; i<n; i++)
			res = res * x;
		return res;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		long n = scanner.nextLong();
		long x = scanner.nextInt();
		System.out.print(power(n,x));
	}
}
