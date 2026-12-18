import java.util.Scanner;

public class Main {
    static long callCount = 0;

    public static void mystery(int n) {
        callCount++;
        if (n <= 0) {
            return;
        }
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        callCount = 0;
        mystery(n);
        System.out.println("\n(calls: " + callCount + ")");
        sc.close();
    }
}
