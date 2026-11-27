
import java.util.*;

public class ArrayOfInt {

    static public void main(String args[]) {
        ArrayList<Integer> arr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements");
        int n = sc.nextInt();
        System.out.println("enter elements");

        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }

        System.out.println("Original data -> " + arr);
        arr.sort(null);
        System.out.println("Ascending order -> " + arr);
        Collections.sort(arr, Collections.reverseOrder());
        System.out.println("Descending order -> " + arr);
    }
}
