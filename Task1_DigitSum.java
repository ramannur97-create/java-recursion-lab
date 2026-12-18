import java.util.Scanner;

public class Main {
    static long callCount = 0;

    public static long sumDigitsInBase(long n, int base) {
        callCount++;
        if (base < 2) {
            throw new IllegalArgumentException("Base must be >= 2");
        }
        if (n < 0) {
            return sumDigitsInBase(-n, base);
        }
        if (n == 0) {
            return 0;
        }
        return (n % base) + sumDigitsInBase(n / base, base);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        int base = scanner.nextInt();

        callCount = 0;
        long result = sumDigitsInBase(n, base);
        System.out.println(result + " (calls: " + callCount + ")");
        scanner.close();
    }
}
