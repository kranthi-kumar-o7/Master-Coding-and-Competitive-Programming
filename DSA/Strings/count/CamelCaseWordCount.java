import java.util.*;
class CamelCaseWordCount{
    static int camelCaseCount(String s1)
    {
        int count=1;
        for(int i=0;i<s1.length();i++)
        {
            if(Character.isUpperCase(s1.charAt(i)))
               count++;
        }
        return count;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String: ");
        String s=sc.nextLine();
        System.out.print("CamelCount is: "+camelCaseCount(s));
    }
}