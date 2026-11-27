
import java.util.*;

class PangramEx3 {

    static boolean isPangram(String s1) {
        s1.toLowerCase();
        HashSet<Character> hs = new HashSet<>();
        for (char c : s1.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                hs.add(c);
            }
        }
        return hs.size() == 26;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        boolean res = isPangram(s);
        System.out.print((res == true) ? "Yes,it is Pangram" : "No,not a Pangram");
    }
}
