//given a string that contains inly  upper case english alphabet letters. now remove consecutive duplicates

import java.util.*;

class RemoveDuplicates2 {

    static String removeDuplicates(String s1) {
        s1 = s1.toUpperCase();
        StringBuilder sb = new StringBuilder();
        int i = 0, j = 0;
        int n = s1.length();
        while (j < n) {
            while (j < n && s1.charAt(i) == s1.charAt(j)) {
                j++;
            }
            sb.append(s1.charAt(i));
            i = j;
        }
        return sb.toString();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        System.out.print("String after removing duplicates: " + removeDuplicates(s));
    }
}
