//given a line of String, reverse the words of the String
import java.util.*;
class ReverseStringWords{
    static String[] reverseStringWords(String s1){
       String str[]=s1.split(" ");
       int l=0;
       int r=str.length-1;
       while(l<r)
       {
        String temp=str[l];
        str[l]=str[r];
        str[r]=temp;
        l++;
        r--;
       }
       return str;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("Words in given string  are: ");
        String word[]=reverseStringWords(s);
        for(String val:word)
          System.out.print(val+" ");
    }
}