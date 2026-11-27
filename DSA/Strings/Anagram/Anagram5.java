
import java.util.*;

class Anagram5 {

    public static void main(String srgs[]) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        if (t.length() != s.length()) {
            System.out.println("not an anagram");
            return;
        }
        char s1[] = s.toCharArray();
        char t1[] = t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(t1);
        if (String.valueOf(s1).equals(String.valueOf(t1))) {
            System.out.println("anagram");
        } else {
            System.out.println("not an anagram");

        }
    }

}
