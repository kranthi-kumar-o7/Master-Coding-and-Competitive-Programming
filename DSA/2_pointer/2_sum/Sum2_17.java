
import java.util.*;

class Sum2_17 {

    static ArrayList<ArrayList<Integer>> sum2(int a[], int n, int t) {
        ArrayList<ArrayList<Integer>> rs = new ArrayList<>();
        HashMap<Integer,Integer> hs=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            if(hs.containsKey(t-a[i]))
            {
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(a[i]);
                temp.add(t-a[i]);
                rs.add(temp);
            }
            hs.put(a[i],i);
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