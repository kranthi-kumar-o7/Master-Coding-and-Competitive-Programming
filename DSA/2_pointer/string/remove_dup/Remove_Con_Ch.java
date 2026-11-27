import java.util.*;
class Remove_Con_Ch
{
    static String remove(String s)
    {
        Stack<Character> st=new Stack<>();
        int i=0,n=s.length();
        while(i<n)
        {
            st.push(s.charAt(i));
            i++;
            while(i<n && st.peek()==s.charAt(i))
            {
                i++;
            }
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:st)
        {
            sb.append(ch);
        }
        return sb.toString();
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter String");
        String s=sc.next();
        System.out.println(remove(s));
    }
}