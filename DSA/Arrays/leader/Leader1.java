
import java.util.*;

class Leader1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of the array ");
        int n = sc.nextInt();
        int a[] = new int[n];

        System.out.println("enter array elements ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        ArrayList<Integer> rs = new ArrayList<>();
        int f;
        for (int i = 0; i < n; i++) {
            f = 0;

            for (int j = i + 1; j < n; j++) {
                if (a[i] < a[j]) {
                    f = 1;
                    break;
                }
            }

            if (f == 0) {
                rs.add(a[i]);
            }
        }

        System.out.println("Leaders " + rs);
    }
}
