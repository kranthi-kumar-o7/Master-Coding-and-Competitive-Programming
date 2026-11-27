
import java.util.*;

class Sum2_6 {

    static ArrayList<Integer> sum2(int a[], int n, int t) {
        ArrayList<Integer> rs=new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] + a[j] == t) {
                    rs.add(a[i]);
                    rs.add(a[j]);
                    return rs;
                }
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
