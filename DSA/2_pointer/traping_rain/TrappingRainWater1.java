import java.util.ArrayList;
import java.util.*;
public class TrappingRainWater1 {
	public static int pairs(int a[],int n) 
	{
		int p=0;
        for(int i=0; i<n; i++)
        {
        		int lmax=0,rmax=0;
        		for(int j=0; j<=i; j++)
        		{
        			if(a[j] > lmax)
					lmax = a[j];	
        		}
        		for(int k=i; k<n; k++)
        		{
        			if(a[k] > rmax)
					rmax = a[k];	
        		}
        		p+= Math.min(lmax,rmax)-a[i];
        }
        return p;
    }
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();
        System.out.println(pairs(a,n));
        s.close();
    }
}
