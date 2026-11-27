
import java.util.*;

class ContainsVowels {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String a[] = s.split(" ");

        for (int i = 0; i < a.length; i++) {
            if (!(a[i].contains("a") || a[i].contains("e") || a[i].contains("i") || a[i].contains("o") || a[i].contains("u"))) {
                System.out.println(a[i]);
            }
        }
    }
}
