//given a string, verify whether it is a palindrome or not. A string is said to be palindrome if the original and reverse of the string are equal.
//using operator overloading

import java.util.*;

class StringPalindrome1 {

    static String reverse(String s1) {
        String str = "";
        for (int i = s1.length() - 1; i >= 0; i--) {
            str = str + s1.charAt(i);
        }
        return str;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.next();
        String rev = reverse(s);
        System.out.print((rev.equals(s)) ? "Palindrome" : "Not Palindrome");
    }
}
