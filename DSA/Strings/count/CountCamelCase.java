import java.util.*;
class CountCamelCase
{
    static int countCamelCase(String s1)
    {
        int count=0;
        for(int i=0;i<s1.length();i++)
        {
            char c=s1.charAt(i);
            if(Character.isUpperCase(c))
               count++;
        }
        return count;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("Number of camel letters are: "+countCamelCase(s));
    }
}