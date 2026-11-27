import java.util.*;
public class LinkedListEx1 {
	  public static void main(String[] args) {
	     Scanner sc = new Scanner(System.in);
	     LinkedList<Integer> list = new LinkedList<>();
	     int ch, subCh, value, index;
	     do {
	            System.out.println("\n MAIN MENU ");
	            System.out.println("1. Add");
	            System.out.println("2. Remove");
	            System.out.println("3. Display");
	            System.out.println("4. Search");
	            System.out.println("5. Size");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");
	            ch = sc.nextInt();
	            switch (ch) {
	                case 1:
	                    System.out.println("\n ADD MENU ");
	                    System.out.println("1. Add");
	                    System.out.println("2. Add First");
	                    System.out.println("3. Add Last");
	                    System.out.print("Enter your choice: ");
	                    subCh = sc.nextInt();
	                    switch (subCh) {
	                        case 1:
	                            System.out.print("Enter element: ");
	                            value = sc.nextInt();
	                            list.add(value);
	                            System.out.println("Element added successfully.");
	                            break;
	                        case 2:
	                            System.out.print("Enter element: ");
	                            value = sc.nextInt();
	                            list.addFirst(value);
	                            System.out.println("Element added at first.");
	                            break;
	                        case 3:
	                            System.out.print("Enter element: ");
	                            value = sc.nextInt();
	                            list.addLast(value);
	                            System.out.println("Element added at last.");
	                            break;
	                        default:
	                            System.out.println("Invalid Add choice.");
	                    }
	                    break;
	                case 2:
	                    System.out.println("\n REMOVE MENU ");
	                    System.out.println("1. Remove");
	                    System.out.println("2. Remove First");
	                    System.out.println("3. Remove Last");
	                    System.out.print("Enter your choice: ");
	                    subCh = sc.nextInt();
	                    switch (subCh) {
	                        case 1:
	                            System.out.print("Enter index to remove: ");
	                            index = sc.nextInt();
	                            if (index >= 0 && index < list.size()) {
	                                list.remove(index);
	                                System.out.println("Element removed successfully.");
	                            } else
	                                System.out.println("Invalid index.");
	                            break;
	                        case 2:
	                            if (!list.isEmpty()) {
	                                list.removeFirst();
	                                System.out.println("First element removed.");
	                            } else
	                                System.out.println("List is empty.");
	                            break;
	                        case 3:
	                            if (!list.isEmpty()) {
	                                list.removeLast();
	                                System.out.println("Last element removed.");
	                            } else
	                                System.out.println("List is empty.");
	                            break;
	                        default:
	                            System.out.println("Invalid Remove choice.");
	                    }
	                    break;
	                case 3:
	                    System.out.println("\n--- DISPLAY MENU ---");
	                    System.out.println("1. Get");
	                    System.out.println("2. Get First");
	                    System.out.println("3. Get Last");
	                    System.out.print("Enter your choice: ");
	                    subCh = sc.nextInt();
	                    switch (subCh) {
	                        case 1:
	                            System.out.print("Enter index: ");
	                            index = sc.nextInt();
	                            if (index >= 0 && index < list.size()) {
	                                System.out.println("Element: " + list.get(index));
	                            } else
	                                System.out.println("Invalid index.");
	                            break;

	                        case 2:
	                            if (!list.isEmpty()) {
	                                System.out.println("First element: "
	                                        + list.getFirst());
	                            } else
	                                System.out.println("List is empty.");
	                            break;
	                        case 3:
	                            if (!list.isEmpty()) {
	                                System.out.println("Last element: "
	                                        + list.getLast());
	                            } else {
	                                System.out.println("List is empty.");
	                            }
	                            break;
	                        default:
	                            System.out.println("Invalid Display choice.");
	                    }
	                    break;
	                case 4:
	                    System.out.println("\n--- SEARCH MENU ---");
	                    System.out.println("1. Contains");
	                    System.out.println("2. Index Of");
	                    System.out.println("3. Last Index Of");
	                    System.out.print("Enter your choice: ");
	                    subCh = sc.nextInt();
	                    switch (subCh) {
	                        case 1:
	                            System.out.print("Enter element to search: ");
	                            value = sc.nextInt();
	                            if (list.contains(value)) {
	                                System.out.println("Element found.");
	                            } else
	                                System.out.println("Element not found.");
	                            break;
	                        case 2:
	                            System.out.print("Enter element to search: ");
	                            value = sc.nextInt();
	                            index = list.indexOf(value);
	                            if (index != -1) {
	                                System.out.println("First occurrence at index: "
	                                        + index);
	                            } else
	                                System.out.println("Element not found.");
	                            break;
	                        case 3:
	                            System.out.print("Enter element to search: ");
	                            value = sc.nextInt();
	                            index = list.lastIndexOf(value);
	                            if (index != -1) {
	                                System.out.println("Last occurrence at index: "
	                                        + index);
	                            } else {
	                                System.out.println("Element not found.");
	                            }
	                            break;
	                        default:
	                            System.out.println("Invalid Search choice.");
	                    }
	                    break;
	                case 5:
	                    System.out.println("\nSize of LinkedList: " + list.size());
	                    break;
	                case 6:
	                    System.out.println("Exiting program...");
	                    break;
	                default:
	                    System.out.println("Invalid choice.");
	            }

	        } while (ch != 6);
	    }
	}
