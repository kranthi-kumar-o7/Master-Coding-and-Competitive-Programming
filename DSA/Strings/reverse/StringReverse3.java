import java.util.*;
class StringReverse3{
    static String reverse(String s1){
       Stack<Character> st=new Stack<>();
       char ch[]=new char[s1.length()];
       for(int i=0;i<s1.length();i++)
          st.push(s1.charAt(i));
        for(int i=0;i<s1.length();i++)
            ch[i]=st.pop();
        return String.valueOf(ch);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("String Before reverse: "+s);
        System.out.print("\nString After reverse: "+reverse(s));
    }
}