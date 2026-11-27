import java.math.BigInteger;
import java.util.*;
class BigIntegerEx
{
	static BigInteger fact(int n)
	{
		BigInteger f=BigInteger.ONE;
		for(int i=1;i<=n;i++)
		 f=f.multiply(BigInteger.valueOf(i));
	 return f;
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		BigInteger f=fact(n);
		System.out.println(n+" Factorial is "+f);
	}
}