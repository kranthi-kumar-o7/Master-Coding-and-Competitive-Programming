import java.util.*;
public class SquareRootOfN1 {
	public static int sqrt(int n)
	{
		int l=1,h=n/2,res=0;
		while(l<=h)
		{
			int m = l + (h-l)/2;
			if(m*m == n)
				return m;
			else if(m*m < n) {
				res = m;
				l = m+1;
			}
			else {
				h = m-1;
			}
		}
		return res;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		System.out.print(sqrt(n));
	}
}
