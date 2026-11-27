import java.util.*;
public class FindNoOfRotations2 {
	public static int rotate(int a[],int n)
	{
        int l=0;
        int h=n-1;
        while(l<=h)
        {
            int m = l + (h-l)/2;
            //System.out.println(l+" "+h+" "+m);
            if(m==l && m==h)
            {
                return a[m];
            }
            else if(a[m]>a[m+1])
            {
                //System.out.println(a[m]);
                return a[m+1];
            }
            else if(a[m]<=a[h])
            {
                h=m;
            }
            else
            {
                l=m+1;
            }
        }
        return a[0];
	}
	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter no.of elements");
		int n = scanner.nextInt();
		int a[] = new int[n];
		for(int i=0; i<n; i++)
			a[i] = scanner.nextInt();
		System.out.print(rotate(a,n));
		scanner.close();
	}
}
