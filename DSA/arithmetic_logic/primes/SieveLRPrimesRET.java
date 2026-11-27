
import java.util.*;

class SieveLRPrimesRET {

    static ArrayList<Integer> primes(int l, int r) {
        boolean p[] = new boolean[r + 1];
        ArrayList<Integer> prime = new ArrayList<>();

        for (int i = 2; i <= r; i++) {
            p[i] = true;
        }

        for (int i = 2; i * i <= r; i++) {
            if (p[i]) {
                for (int j = i + i; j <= r; j += i) {
                    p[j] = false;
                }
            }
        }
        for (int i = l; i <= r; i++) {
            if (p[i]) {
                prime.add(i);
            }
        }
        return prime;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt(), r = sc.nextInt();
        ArrayList<Integer> val = primes(l, r);

        for (int i : val) {
            System.out.print(i + " ");
        }
    }
}
