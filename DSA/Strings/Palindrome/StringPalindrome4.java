//given a string, verify whether it is a palindrome or not. A string is said to be palindrome if the original and reverse of the string are equal.
//using two pointer algorithm

import java.util.*;

class StringPalindrome4 {

    static String reverse(String s1) {
        char ch[] = s1.toCharArray();
        int l = 0;
        int r = ch.length - 1;
        while (l < r) {
            char temp = ch[l];
            ch[l] = ch[r];
            ch[r] = temp;
            l++;
            r--;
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
