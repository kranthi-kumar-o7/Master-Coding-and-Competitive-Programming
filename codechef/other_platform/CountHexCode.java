import java.util.Scanner;

public class CountHexCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String result = "";
        
        int count = 1;
        
        for (int i = 0; i < s.length(); i++) {
            if (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
                count++;
            } else {
                result = result + Integer.toHexString(count) + s.charAt(i);
                count = 1;
            }
        }
        
        System.out.println(result);
        sc.close();
    }
}