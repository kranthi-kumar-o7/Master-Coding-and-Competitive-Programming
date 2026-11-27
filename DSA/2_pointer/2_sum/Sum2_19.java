
import java.util.*;

class Sum2_19 {

    static ArrayList<ArrayList<Integer>> sum2(int a[], int n, int t) {
        ArrayList<ArrayList<Integer>> rs = new ArrayList<>();
        Arrays.sort(a);
        n--;
        int i = 0;
        while (i < n) {
            int s = a[i] + a[n];
            if (s == t) {
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(a[i]);
                temp.add(a[n]);
                rs.add(temp);
                i++;
                n--;
            } else if (s > t) {
                n--;
            } else {
                i++;
            }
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
