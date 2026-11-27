package TwoPointerTechnique;
import java.util.*;
public class HappyNumber 
{
    public static boolean happy(int n)
    {
        HashSet<Integer> hs = new HashSet<>();
        while (n != 1 && !hs.contains(n))
        {
            hs.add(n);
            int x = 0;
            while (n > 0)
            {
                int d = n % 10;
                x += d * d;
                n /= 10;
            }
            n = x;
        }
        return n == 1;
    }
    public static void main(String[] args) 
    {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        System.out.print(happy(n));
    }
}