
import java.util.*;

class SortNStrasc {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String a[] = new String[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        for (String val : a) {
            System.out.print(val + " ");
        }
        Arrays.sort(a);
        System.out.println("\nAFTER SORTING");
        for (String val: a) {
            System.out.print(val + " ");
        }
    }
}
