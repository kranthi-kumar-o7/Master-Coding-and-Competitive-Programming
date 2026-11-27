import java.util.*;
public class preSumEx1 {
	  public static void main(String[] args) {
	     Scanner sc = new Scanner(System.in);
	     int n=sc.nextInt();
	     int a[]=new int[n];
	     
	     for(int i=0;i<n;i++)
	     {
		a[i]=sc.nextInt();
	     }

	     int rs[]=new int[n];
	     rs[0]=a[0];
	     for(int i=1;i<n;i++)
	     {
		rs[i]=a[i]-a[i-1];
	     }

	     for(int i=0;i<n;i++)
	     {
		System.out.print(rs[i]+" ");
	     }
	}
}