
import java.util.*;

class Sum2_18 {

    static ArrayList<ArrayList<Integer>> sum2(int a[], int n, int t) {
        ArrayList<ArrayList<Integer>> rs = new ArrayList<>();
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            if(hs.contains(t-a[i]))
            {
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(a[i]);
                temp.add(t-a[i]);
                rs.add(temp);
            }
            hs.add(a[i]);
        }
        return rs;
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