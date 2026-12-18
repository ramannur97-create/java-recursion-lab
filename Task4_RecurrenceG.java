import java.util.Scanner;

public class Main {
    static long callCount = 0;

    public static long g(int n, long p, long q) {
        callCount++;
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return g(n - 1, p, q) + g(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        callCount = 0;
        long ans = g(n, p, q);
        System.out.println(ans + " (calls: " + callCount + ")");
        sc.close();
    }
}
