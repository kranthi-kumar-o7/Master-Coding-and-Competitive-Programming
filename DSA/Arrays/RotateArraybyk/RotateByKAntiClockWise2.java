
import java.util.*;

class RotateByKAntiClockWise2 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ArrayList size :");
        int n = sc.nextInt();
        ArrayList<Integer> al = new ArrayList<>();
        System.out.println("Enter ArrayList elements");
        for (int i = 0; i < n; i++) {
            al.add(sc.nextInt());
        }

        System.out.println("enter number of positions to shift: ");
        int k = sc.nextInt();
        System.out.println("Before Shifting:" + al);

        for (int i = 0; i < k; i++) {
            int f = al.remove(0);
            al.add(f);
        }
        System.out.print("After Shifitng:" + al);
    }
}
