
import java.util.*;

class Anagram2 {

    public static void main(String srgs[]) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        if (t.length() != s.length()) {
            System.out.println("not an anagram");
            return;
        }
        HashMap<Character, Integer> s1 = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            s1.put(ch, s1.getOrDefault(ch, 0) + 1);
            ch = t.charAt(i);
            s1.put(ch, s1.getOrDefault(ch, 0) - 1);
        }

        Set<Character> k = s1.keySet();
        for (char ke : k) {
            if (s1.get(ke) != 0) {
                System.out.println("not an anagram");
                return;
            }
        }
        System.out.println("anagram");
    }

}
