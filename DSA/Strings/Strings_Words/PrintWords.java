
import java.util.*;

class PrintWords {

    static String[] printWords(String s1) {
        String str[] = s1.split(" ");
        return str;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        System.out.print("Words in given string  are: ");
        String word[] = printWords(s);
        for (String val : word) {
            System.out.println(val + " ");
        }
    }
}
