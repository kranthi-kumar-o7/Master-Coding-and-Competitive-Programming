
import java.util.*;

class SortStu3 {

    int rollno;
    String sname, branch;
    double cgpa;

    public SortStu3(String n, int rno, String b, double cgpa) {
        rollno = rno;
        sname = n;
        branch = b;
        this.cgpa = cgpa;
    }

    static void display(ArrayList<SortStu3> arr) {
        System.out.println("DATA AFTER APLYING SORTING");
        int i = 1;

        for (SortStu3 st : arr) {
            System.out.println(i + ".\t" + st.sname + "\t" + st.rollno + "\t" + st.branch + "\t" + st.cgpa);
            i++;
        }
    }

    public static void main(String args[]) {
        ArrayList<SortStu3> stu = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int roll;
        String name, br;
        double c;

        System.out.println("Enter number of students ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("enter student " + (i + 1) + " record(name, rollno, branch, cgpa)");
            System.out.print("NAME - > ");
            sc.nextLine();
            name = sc.nextLine();
            System.out.print("ROLLNO. - > ");
            roll = sc.nextInt();
            System.out.print("BRANCH - > ");
            br = sc.next();
            System.out.print("CGPA - > ");
            c = sc.nextDouble();
            stu.add(new SortStu3(name, roll, br, c));
        }

        int choice = 1;

        while (choice != 5) {
            System.out.println("\n\n********************************** MENU **********************************");
            System.out.println("1. SORT BY NAME");
            System.out.println("2. SORT BY ROLLNO");
            System.out.println("3. SORT BY BRANCH");
            System.out.println("4. SORT BY CGPA");
            System.out.println("5. EXIT");

            System.out.println("------------------------------------------------------------------------------");
            System.out.println("Enter your CHOICE");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Collections.sort(stu, Comparator.comparing((SortStu3 s1) -> s1.sname));
                    display(stu);
                    break;
                case 2:
                    Collections.sort(stu, Comparator.comparingInt((SortStu3 s1) -> s1.rollno));
                    display(stu);
                    break;
                case 3:
                    Collections.sort(stu, Comparator.comparing((SortStu3 s1) -> s1.branch));
                    display(stu);
                    break;
                case 4:
                    Collections.sort(stu, Comparator.comparingDouble((SortStu3 s1) -> s1.cgpa));
                    display(stu);
                    break;
                case 5:
                    choice = 5;
                    break;
            }
        }
    }
}
