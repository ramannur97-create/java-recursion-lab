import java.util.Scanner;

public class Main {
    static long slowCalls = 0;
    static long fastCalls = 0;

    public static long modPowLinear(long a, long n, long m) {
        slowCalls++;
        if (m <= 0) {
            throw new IllegalArgumentException("m must be > 0");
        }
        if (m == 1) {
            return 0;
        }
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        if (n == 0) {
            return 1 % m;
        }
        long base = ((a % m) + m) % m;
        return (base * modPowLinear(a, n - 1, m)) % m;
    }

    public static long modPowFast(long a, long n, long m) {
        fastCalls++;
        if (m <= 0) {
            throw new IllegalArgumentException("m must be > 0");
        }
        if (m == 1) {
            return 0;
        }
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        if (n == 0) {
            return 1 % m;
        }
        long half = modPowFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 != 0) {
            long base = ((a % m) + m) % m;
            res = (res * base) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        slowCalls = 0;
        long slowRes = modPowLinear(a, n, m);

        fastCalls = 0;
        long fastRes = modPowFast(a, n, m);

        System.out.println("Linear: " + slowRes + " (calls: " + slowCalls + ")");
        System.out.println("Fast:   " + fastRes + " (calls: " + fastCalls + ")");
        sc.close();
    }
}
