import java.util.Scanner;

public class Main {
    static long moveCount = 0;
    static long callCount = 0;

    public static void solveHanoi(int n, char from, char aux, char to) {
        callCount++;
        if (n <= 0) {
            return;
        }
        solveHanoi(n - 1, from, to, aux);
        moveCount++;
        System.out.println("disk " + n + ": " + from + "->" + to);
        solveHanoi(n - 1, aux, from, to);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        moveCount = 0;
        callCount = 0;
        solveHanoi(n, 'A', 'B', 'C');
        System.out.println(moveCount + " (calls: " + callCount + ")");
        sc.close();
    }
}
