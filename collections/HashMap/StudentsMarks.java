
import java.util.*;

class StudentsMarks {

    public static void main(String args[]) {
        HashMap<String, ArrayList<Integer>> st = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of students ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("enter name of the student " + (i + 1));
            String name = sc.next();
            st.put(name, new ArrayList<Integer>());
            System.out.println("Enter marks for 6 subjects ");
            for (int j = 0; j < 6; j++) {
                int m = sc.nextInt();
                st.get(name).add(m);
            }
        }
        int max = 0;
        String name = "";
        Set<String> s = st.keySet();
        System.out.println("name\ttotal\tavg\tgrade");
        for (String curr : s) {
            ArrayList<Integer> res = st.get(curr);
            int total = 0, avg = 0;
            char grade;
            for (int i = 0; i < 6; i++) {
                total += res.get(i);
            }
            avg = total / 6;
            if (total > max) {
                max = total;
                name = curr;
            }

            if (avg > 90) {
                grade = 'O';
            } else if (avg > 80) {
                grade = 'A';
            } else if (avg > 70) {
                grade = 'B';
            } else if (avg > 60) {
                grade = 'C';
            } else if (avg > 50) {
                grade = 'D';
            } else if (avg >= 35) {
                grade = 'E';
            } else {
                grade = 'F';
            }

            System.out.println(curr + "\t" + total + "\t" + avg + "\t" + grade);
        }
        System.out.println("\nhighest marks student " + name + " " + max);
    }
}
