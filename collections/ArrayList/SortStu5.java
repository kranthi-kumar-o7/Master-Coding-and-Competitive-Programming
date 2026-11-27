
import java.util.*;

class SortStu5 {

    int rollno;
    String sname, branch;
    double cgpa;

    public SortStu5(String n, int rno, String b, double cgpa) {
        rollno = rno;
        sname = n;
        branch = b;
        this.cgpa = cgpa;
    }

    static void display(ArrayList<SortStu5> arr) {
        System.out.println("DATA AFTER APLYING SORTING");
        int i = 1;

        for (SortStu5 st : arr) {
            System.out.println(i + ".\t" + st.sname + "\t" + st.rollno + "\t" + st.branch + "\t" + st.cgpa);
            i++;
        }
    }

    public static void main(String args[]) {
        ArrayList<SortStu5> stu = new ArrayList<>();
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
            stu.add(new SortStu5(name, roll, br, c));
        }

        display(stu);
        Collections.sort(stu, Comparator.comparingDouble((SortStu5 s1) -> s1.cgpa).thenComparing((SortStu5 s2) -> s2.sname));
        display(stu);
    }
}
