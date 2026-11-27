package TwoPointerTechnique;
import java.util.*;
public class VowelAnxiety {
    public static boolean isVowel(char x) 
    {
        return x == 'a' || x == 'e' || x == 'i' || x == 'o' || x == 'u';
    }
    public static String anxiety(String s) {
        StringBuilder x = new StringBuilder(s);
        for (int i = 0; i < x.length(); i++) 
        {
            if (isVowel(x.charAt(i))) 
            {
                int l = 0;
                int r = i - 1;
                while (l < r) {
                    char t = x.charAt(l);
                    x.setCharAt(l, x.charAt(r));
                    x.setCharAt(r, t);
                    l++;
                    r--;
                }
            }
        }
        return x.toString();
    }
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        String x = s.nextLine();
        System.out.print(anxiety(x));

    }
}