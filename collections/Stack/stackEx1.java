
import java.util.*;

class stackEx1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> s = new Stack<>();
        int ch = 0;
        while (ch != 7) {
            System.out.println("=============================MENU=============================");
            System.out.println("1.push         2.pop");
            System.out.println("3.display      4.peak");
            System.out.println("5.size         6.isempty");
            System.out.println("       7.exit");
            System.out.println("Enter your choice ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("enter value ");
                    int val = sc.nextInt();
                    s.push(val);
                    break;
                case 2:
                    System.out.println("value from the top was poped " + s.pop());
                    break;
                case 3:
                    s.stream().forEach(d -> System.out.println(d));
                    break;
                case 5:
                    System.out.println("size of the stack is " + s.size());
                    break;
                case 4:
                    System.out.println("value at the top was " + s.peek());
                    break;
                case 6:
                    System.out.println("is empty ..? " + s.isEmpty());
                    break;
                case 7:
                    break;
                default:
                    System.out.println("enter valid choice ");
                    break;
            }
        }
    }
}
