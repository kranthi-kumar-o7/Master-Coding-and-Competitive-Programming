
import java.util.*;

class Anagram3 {

    public static void main(String srgs[]) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        if (t.length() != s.length()) {
            System.out.println("not an anagram");
            return;
        }
        int s1[] = new int[26];
        int t1[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            s1[ch - 'a']++;
            ch = t.charAt(i);
            t1[ch - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (s1[i] != t1[i]) {
                System.out.println("Not an anagram");
                return;
            }
        }
        System.out.println("anagram");
    }

}
