import java.util.*;
class PangramEx2{
    static boolean isPangram(String s1)
    {
        s1.toLowerCase();
        int bool[]=new int[26];
        for(char c:s1.toCharArray())
        {
            if(c>='a'&&c<='z')
              bool[c-'a']++;
        }
        for(int count:bool)
        {
            if(count==0)
               return false;
        }
        return true;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        boolean res=isPangram(s);
        System.out.print((res==true)?"Yes,it is Pangram":"No,not a Pangram");
    }
}