import java.util.*;
public class SquareRootOfN2 {
	public static int sqrt(int n)
	{
		int i=1;
		while(i * i <= n)
			i++;
		return i-1;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		System.out.print(sqrt(n));
	}
}
