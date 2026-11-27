import java.util.*;
class Sum2_Dup_2
{
    static int countPairs(int a[],int n,int t)
    {
        int c=0;
        int l=0,r=n-1;
        Arrays.sort(a);
        while(l<r)
        {
            int x=a[l]+a[r];
            if(x<t)
            {
                l++;
            }
            else if(x>t)
            {
                r--;
            }
            else
            {
                int c1=0,c2=0;
                int x1=a[l],x2=a[r];
                while(l<r && a[l]==x1)
                {
                    l++;
                    c1++;
                }
                while(l<r && a[r]==x2)
                {
                    r--;
                    c2++;
                }
                if(x1==x2)
                {
                    c1++;
                    c=c+(c1*(c1-1))/2;                }
                else
                {
                    c=c+c1*c2;
                }
            }
        }
        return c;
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
        System.out.println(countPairs(a,n,t));
    }
}