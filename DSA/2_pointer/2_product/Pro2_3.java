
import java.util.*;

class Pro2_3 {

    static boolean sum2(int a[], int n, int t) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            if(t==0 && a[i]==0)
            {
                return true;
            }
            if(a[i]!=0 && t%a[i]==0)
            {
                int x=t/a[i];
                if(hs.contains(x))
                {
                    return true;
                }
                hs.add(a[i]);
            }
        }
        return false;
    }

    public static void main(String args[]) {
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
        System.out.println(sum2(a, n, t));
    }
}