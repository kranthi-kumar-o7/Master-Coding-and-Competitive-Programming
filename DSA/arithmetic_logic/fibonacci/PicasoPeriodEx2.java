import java.util.*;
class PicasoPeriodEx2
{
	static int nthDigits(int n)
	{
		int f[]=new int[300];
		f[0]=0;
		f[1]=1;
		for(int i=2;i<300;i++)
		  f[i]=(f[i-1]+f[i-2])%100;
	  return f[n%300];
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		int dig=nthDigits(n);
		System.out.println(n+" Fibbanoci digits is "+dig);
	}
}