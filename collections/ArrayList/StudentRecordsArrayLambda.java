
import java.util.*;


class StudentRecordsArrayLambda {

    int rollno;
    String sname, branch;
    double cgpa;

    public StudentRecordsArrayLambda(String n, int rno, String b, double cgpa) {
        rollno = rno;
        sname = n;
        branch = b;
        this.cgpa = cgpa;
    }

    static void display(StudentRecordsArrayLambda arr[]) {
        System.out.println("DATA AFTER APLYING SORTING");
        int i = 1;

        for (StudentRecordsArrayLambda st : arr) {
            System.out.println(i + ".\t" + st.sname + "\t" + st.rollno + "\t" + st.branch + "\t" + st.cgpa);
            i++;
        }
    }

    public static void main(String args[]) {
        
        Scanner sc = new Scanner(System.in);
        int roll;
        String name, br;
        double c;

        System.out.println("Enter number of students ");
        int n = sc.nextInt();
        StudentRecordsArrayLambda stu[]=new StudentRecordsArrayLambda[n];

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
            stu[i]=new StudentRecordsArrayLambda(name, roll, br, c);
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
                    Arrays.sort(stu, (s1, s2) -> s1.sname.compareTo(s2.sname));
                    display(stu);
                    break;
                case 2:
                    Arrays.sort(stu, (s1, s2) -> s1.rollno - s2.rollno);
                    display(stu);
                    break;
                case 3:
                    Arrays.sort(stu, (s1, s2) -> s1.branch.compareTo(s2.branch));
                    display(stu);
                    break;
                case 4:
                    Arrays.sort(stu, (s1, s2) -> Double.compare(s1.cgpa, s2.cgpa));
                    display(stu);
                    break;
                case 5:
                    choice = 5;
                    break;
            }
        }
    }
}
