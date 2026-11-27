import java.util.*;
class SumPairClosest
{
    static int[] sumClose(int a[],int n,int t)
    {
        Arrays.sort(a);
        int min=Integer.MIN_VALUE;
        int l=0;
        int r=n-1;
        int rs[]=new int[2];
        while(l<r)
        {
            int s=a[l]+a[r];
            int diff=Math.abs(s-t);
            if(diff==0)
            {
                return new int[]{a[l],a[r]};
            }
            if(diff<min)
            {
                min=diff;
                rs[0]=a[l];
                rs[1]=a[r];
            }
            if(s<t)
            {
                l++;
            }
            else
            {
                r--;
            }
        }
        return rs;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of the array");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("enter array values ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("enter target value ");
        int t = sc.nextInt();
        int rs[]=sumClose(a,n,t);
        System.out.println(rs[0]+" "+rs[1]);
    }
}