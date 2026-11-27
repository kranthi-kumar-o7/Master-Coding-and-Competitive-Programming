
import java.util.*;

class ArrayListMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int choice = 1, val, pos;

        while (choice != 8) {
            System.out.println("\n\n********************************** MENU **********************************");
            System.out.println("1. APPEND VALUE                         5. READ SPECIFIC DATA");
            System.out.println("2. INSERT VALUE                         6. READ ENTIRE ARRAYLIST");
            System.out.println("3. REMOVE BY INDEX                      7. SEARCH VALUE");
            System.out.println("4. REMOVE BY VALUE                      8. EXIT");

            System.out.println("------------------------------------------------------------------------------");
            System.out.println("Enter your CHOICE");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter an INTEGER value to append");
                    val = sc.nextInt();
                    arr.add(val);
                    System.out.println("Value APPENDED to the ARRAYLIST");
                    break;
                case 2:
                    System.out.println("Enter INDEX ( 0 - " + arr.size() + " ) & INTEGER value to insert");
                    pos = sc.nextInt();
                    val = sc.nextInt();
                    if (pos >= 0 && pos <= arr.size()) {
                        arr.add(pos, val);
                        System.out.println("Value INSERTED to the ARRAYLIST");
                        break;
                    }
                    System.out.println("INVALID INDEX POSITION");
                    break;
                case 3:
                    System.out.println("Enter INDEX( 0 - " + arr.size() + " ) to REMOVE");
                    pos = sc.nextInt();
                    if (pos >= 0 && pos < arr.size()) {
                        arr.remove(pos);
                        System.out.println("Value REMOVED from the ARRAYLIST");
                        break;
                    }
                    System.out.println("INVALID INDEX POSITION");
                    break;
                case 4:
                    System.out.println("Enter INTEGER value  to REMOVE");
                    val = sc.nextInt();
                    /*if (arr.remove(val)) {
                        System.out.println("Value REMOVED from ARRAYLIST");
                        break;
                    }*/
                    arr.remove(Integer.valueOf(val));
                    System.out.println("Value REMOVED from ARRAYLIST");
                    break;
                case 5:
                    System.out.println("Enter INDEX( 0 - " + arr.size() + " ) to READ the data");
                    pos = sc.nextInt();
                    if (pos >= 0 && pos < arr.size()) {
                        System.out.println("DATA => " + arr.get(pos));
                        break;
                    }
                    System.out.println("INVALID INDEX POSITION");
                    break;
                case 6:
                    System.out.print("DATA in the ARRAYLIST => ");
                    for (int i : arr) {
                        System.out.print(i + " ");
                    }
                    break;
                case 7:
                    System.out.println("Enter a INTEGER value to SEARCH");
                    val = sc.nextInt();
                    pos = arr.indexOf(val);
                    if (pos == -1) {
                        System.out.println("VALUE DOESN't exist in the ARRAYLIST");
                        break;
                    }
                    System.out.println("VALUE present in " + pos + " position");
                    break;
                case 8:
                    choice = 8;
                    break;
                default:
                    System.out.println("Enter VALID CHOICE");
                    break;

            }
        }
    }
}
