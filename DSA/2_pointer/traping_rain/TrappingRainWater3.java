import java.util.*;
public class TrappingRainWater3 {
		public static int trapRainWater(int a[],int n)
		{
		   int p[]=new int[n];
		   int s[]=new int[n];
		   int water=0;
		   p[0]=a[0];
		   s[n-1]=a[n-1];
		   for(int i=1;i<n;i++)
		    p[i]=Math.max(a[i],p[i-1]);
	           for(int i=n-2;i>=0;i--)
		    s[i]=Math.max(a[i],s[i+1]);
		   for(int i=0;i<n;i++)
		   {
		     water+=Math.min(p[i],s[i])-a[i];
		   }
	         return water;

		}
		public static void main(String args[])
	       {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter n value: ");
	        int n = sc.nextInt();
	        int a[] = new int[n];
	        System.out.println("Enter Elements");
	        for(int i=0;i<n;i++)
	        {
	          a[i] = sc.nextInt();
	        } 
	  	System.out.println(trapRainWater(a,n)); 
	    }
	}
