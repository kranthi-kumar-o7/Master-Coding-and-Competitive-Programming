import java.util.*;
class PangramEx1{
    static boolean isPangram(String s1)
    {
        s1.toLowerCase();
        HashMap<Character,Integer> hm=new HashMap<>();
        for(char c:s1.toCharArray())
        {
            if(c>='a' && c<='z')
              hm.put(c,hm.getOrDefault(c,0)+1);
        }
        return hm.size()==26;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        boolean res=isPangram(s);
        System.out.print((res==true)?"Yes Pangram":"No Pangram");
    }
}