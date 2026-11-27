import java.util.*;
public class TrappingRainWater2 {
	public static int pairs(int a[],int n) 
	{
		int l=0,r=n-1,lmax=0,rmax=0,water=0;
		while(l <= r)
		{
			if(a[l] < a[r])
			{
				if(a[l] > lmax)
					lmax = a[l];
				else
					water += lmax - a[l];
				l++;
			}
			else
			{
				if(a[r] > rmax)
					rmax = a[r];
				else
					water += rmax - a[r];
				r--;
			}
		}
		return water;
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
