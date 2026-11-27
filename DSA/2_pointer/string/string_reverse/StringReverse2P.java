
import java.util.*;

class StringReverse2P {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.next();
        char a[]=s.toCharArray();
        int l = 0;
        int r = s.length() - 1;
        while (l < r) {
            char temp=a[l];
            a[l]=a[r];
            a[r]=temp;
            l++;
            r--;
        }
        System.out.println("reverse of the string is "+String.valueOf(a));
    }
}