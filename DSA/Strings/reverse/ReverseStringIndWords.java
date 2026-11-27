//Given a line of String as input, reverse each individual word in place
import java.util.*;
class ReverseStringIndWords{
    static String reverseStringIndWords(String s1){
       String str[]=s1.split(" ");
       StringBuilder res=new StringBuilder();
       for(int i=0;i<str.length;i++)
       {
           StringBuilder sb = new StringBuilder(str[i]);
            res.append(sb.reverse());
            if (i < str.length - 1) 
            res.append(" ");    
       }
       return res.toString();
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("reversed words in given string  are: ");
        String rev=reverseStringIndWords(s);
        System.out.print(rev);
    }
}