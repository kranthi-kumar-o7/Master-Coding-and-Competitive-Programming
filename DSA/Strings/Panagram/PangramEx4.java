import java.util.*;
class PangramEx4{
    static boolean isPangram(String s1)
    {
        s1.toLowerCase();
        int count=0;
        boolean bool[]=new boolean[26];
        for(char c:s1.toCharArray())
        {
            if(c>='a'&&c<='z'){
            int index=c-'a';
            if(!bool[index])
            {
                bool[index]=true;
                count++;
            }
            }
            if(count==26)
              return true;
        }
        return false;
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