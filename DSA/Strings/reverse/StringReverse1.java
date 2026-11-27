import java.util.*;
class StringReverse1
{
    static String reverse(String s1)
    {
        StringBuilder str=new StringBuilder();
        for(int i=s1.length()-1;i>=0;i--)
          str.append(s1.charAt(i));
        return str.toString();
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("String Before reverse: "+s);
        System.out.print("\nString After reverse: "+reverse(s));
    }
}