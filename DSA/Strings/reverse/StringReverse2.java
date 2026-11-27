import java.util.*;
class StringReverse2{
    static String reverse(String s1){
        char ch[]=s1.toCharArray();
        int l=0;
        int r=ch.length-1;
        while(l<r){
            char temp=ch[l];
            ch[l]=ch[r];
            ch[r]=temp;
            l++;
            r--;
        }
        return String.valueOf(ch);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s=sc.nextLine();
        System.out.print("String Before reverse: "+s);
        System.out.print("\nString After reverse: "+reverse(s));
    }
}