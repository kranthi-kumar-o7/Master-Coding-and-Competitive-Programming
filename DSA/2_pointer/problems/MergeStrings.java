//you given two strings of length m and n. now merger those alternatively and build a new string 

import java.util.*;

class MergeStrings {

    static String merge(String s1, String s2) {
        StringBuilder sb = new StringBuilder();
        int m = s1.length();
        int n = s2.length();
        int i = 0, j = 0;
        while (i < m && j < n) {
            sb.append(s1.charAt(i));
            i++;
            sb.append(s2.charAt(j));
            j++;
        }
        while (i < m) {
            sb.append(s1.charAt(i));
            i++;
        }
        while (j < n) {
            sb.append(s2.charAt(j));
            j++;
        }
        return sb.toString();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String1: ");
        String s1 = sc.nextLine();
        System.out.print("Enter a String2: ");
        String s2 = sc.nextLine();
        System.out.print("Merged String is: " + merge(s1, s2));
    }
}
