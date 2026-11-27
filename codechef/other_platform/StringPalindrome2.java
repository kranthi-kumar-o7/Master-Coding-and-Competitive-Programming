import java.util.*;

class StringPalindrome2 {

    static String reverse(String s1) {
        StringBuilder sb = new StringBuilder();
        for (int i = s1.length() - 1; i >= 0; i--) {
            sb.append(s1.charAt(i));
        }
        return sb.toString();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.next();
        String rev = reverse(s);
        System.out.print((rev.equals(s)) ? "Palindrome" : "Not Palindrome");
    }
}
