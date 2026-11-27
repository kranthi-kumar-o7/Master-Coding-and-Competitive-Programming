//given a string, verify whether it is a palindrome or not. A string is said to be palindrome if the original and reverse of the string are equal.
//using stack

import java.util.*;

class StringPalindrome3 {

    static String reverse(String s1) {
        Stack<Character> st = new Stack<>();
        char ch[] = new char[s1.length()];
        for (int i = 0; i < s1.length(); i++) {
            st.push(s1.charAt(i));
        }
        for (int i = 0; i < s1.length(); i++) {
            ch[i] = st.pop();
        }
        return String.valueOf(ch);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.next();
        String rev = reverse(s);
        System.out.print((rev.equals(s)) ? "Palindrome" : "Not Palindrome");
    }
}
