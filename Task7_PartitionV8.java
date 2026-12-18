import java.util.Scanner;

public class Main {
    static long callCount = 0;

    public static void partitions(int remaining, int maxPart, String current) {
        callCount++;
        if (remaining == 0) {
            System.out.println(current.trim());
            return;
        }
        int start = Math.min(remaining, maxPart);
        partitionsRec(remaining, start, current, 1);
    }

    private static void partitionsRec(int remaining, int part, String current, int step) {
        if (part < 1) {
            return;
        }
        partitions(remaining - part, part, current + part + " ");
        partitionsRec(remaining, part - 1, current, step + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        callCount = 0;
        partitions(n, n, "");
        System.out.println("(calls: " + callCount + ")");
        sc.close();
    }
}
