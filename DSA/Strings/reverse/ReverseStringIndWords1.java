//Given a line of String, reverse the entire string character by character
import java.util.*;
class ReverseStringIndWords1{
    static String reverseStringIndWords1(String s1){
      char[] res = s1.toCharArray();
        int l = 0;
        int r = res.length - 1;
        while (l < r) {
            char temp = res[l];
            res[l] = res[r];
            res[r] = temp;
            l++;
            r--;
        }
        return String.valueOf(res);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("reversed words in given string  are: ");
        String rev=reverseStringIndWords1(s);
        System.out.print(rev);
    }
}