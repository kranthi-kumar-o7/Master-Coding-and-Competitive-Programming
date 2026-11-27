
import java.util.*;

class StringPalindrome5 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.next();
        int l = 0;
        int r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                System.out.println("Not a palindrome");
                return;
            }
            l++;
            r--;
        }
        System.out.println("palindrome");
    }
}
