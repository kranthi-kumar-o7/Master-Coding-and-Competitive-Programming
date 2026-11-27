package TwoPointerTechnique;

import java.util.Scanner;

public class SubSequenceOrNot {
	public static boolean subseq(String s1,String s2)
	{
		int n1 = s1.length(),n2 = s2.length();
		int i=0,j=0;
		while(i<n1 && j<n2)
		{
			if(s1.charAt(i) == s2.charAt(j))
			{
				i++;
				j++;
			}
			else
				j++;
			if(i == n1)
				return true;
		}
		return false;
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		String s1 = scanner.nextLine();
		String s2 = scanner.nextLine();
		System.out.print(subseq(s1,s2));
	}
}
