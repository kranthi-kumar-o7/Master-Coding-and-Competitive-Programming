import java.util.*;
class CountWords{
    static int countWords(String s1){
       String str[]=s1.split(" ");
       return str.length;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("Number of words: "+countWords(s));
    }
}