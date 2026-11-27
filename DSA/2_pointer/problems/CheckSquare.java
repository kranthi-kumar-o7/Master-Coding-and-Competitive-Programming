package TwoPointerTechnique;

import java.util.Arrays;
import java.util.Scanner;

public class CheckSquare {
	public static boolean square(int c)
	{
		int r = (int)Math.sqrt(c);
		int l=1; 
		while(l < r)
		{
			if(l*l + r*r == c)
				return true;
			else if(l*l + r*r < c)
				l++;
			else
				r--;
		}
		return false;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		int x = scanner.nextInt();
		System.out.print(square(x));
	}
}
