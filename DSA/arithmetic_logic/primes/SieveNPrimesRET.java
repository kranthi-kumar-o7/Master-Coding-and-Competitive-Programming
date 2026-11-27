
import java.util.*;

class SieveNPrimesRET {

    static ArrayList<Integer> primes(int n) {
        boolean p[] = new boolean[n + 1];
        ArrayList<Integer> prime = new ArrayList<>();

        for (int i = 2; i <= n; i++) {
            p[i] = true;
        }

        for (int i = 2; i * i <= n; i++) {
            if (p[i]) {
                for (int j = i + i; j <= n; j += i) {
                    p[j] = false;
                }
            }
        }
        for (int i = 2; i <= n; i++) {
            if (p[i]) {
                prime.add(i);
            }
        }
        return prime;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> val = primes(n);
        for (int i : val) {
            System.out.print(i + " ");
        }
    }
}
