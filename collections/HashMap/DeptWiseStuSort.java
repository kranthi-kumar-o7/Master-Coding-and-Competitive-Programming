
import java.lang.reflect.Array;
import java.util.*;

class Student {

    String name;
    int roll;
    int total;
    float cgpa;

    Student(String name, int roll, int total, float cgpa) {
        this.name = name;
        this.roll = roll;
        this.total = total;
        this.cgpa = cgpa;
    }
}

class DeptWiseStuSort {

    public static void main(String args[]) {
        HashMap<String, ArrayList<Student>> dept = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("enter number of departements ");
        int dn = sc.nextInt();

        for (int i = 0; i < dn; i++) {
            System.out.println("enter departement ");
            String dname = sc.next();
            dept.put(dname, new ArrayList<Student>());

            System.out.println("enter number of student in " + dname + " departement");
            int n = sc.nextInt();
            for (int j = 0; j < n; j++) {
                System.out.println("enter student " + (j + 1) + " details (name,rollno,total_marks,cgpa)");
                String name = sc.next();
                int roll = sc.nextInt();
                int total = sc.nextInt();
                float cgpa = sc.nextInt();

                dept.get(dname).add(new Student(name, roll, total, cgpa));
            }
        }

        Set<String> dept_curr = dept.keySet();

        for (String curr : dept_curr) {
            ArrayList<Student> arr = dept.get(curr);
            Collections.sort(arr, (Student s1, Student s2) -> Float.compare(s2.cgpa, s1.cgpa));
            System.out.println("--------------------------" + curr + " student details " + "--------------------------");
            System.out.println("name\trollno\ttotal_marks\tcgpa");
            for (Student curr_stu : arr) {
                System.out.println(curr_stu.name + "\t" + curr_stu.roll + "\t" + curr_stu.total + "\t\t" + curr_stu.cgpa);
            }
            System.out.println();
            System.out.println("total number of students in " + curr + " are " + arr.size());
        }
    }
}
