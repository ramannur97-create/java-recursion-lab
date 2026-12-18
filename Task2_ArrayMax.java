import java.util.Scanner;

public class Main {
    static long callCount = 0;

    public static int findMax(int[] arr, int index) {
        callCount++;
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        if (index == arr.length - 1) {
            return arr[index];
        }
        int restMax = findMax(arr, index + 1);
        return Math.max(arr[index], restMax);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            System.out.println("Empty input");
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive");
            scanner.close();
            return;
        }
        int[] arr = new int[n];
        readArray(scanner, arr, 0);

        callCount = 0;
        int maxVal = findMax(arr, 0);
        System.out.println(maxVal + " (calls: " + callCount + ")");
        scanner.close();
    }

    private static void readArray(Scanner scanner, int[] arr, int i) {
        if (i == arr.length) {
            return;
        }
        arr[i] = scanner.nextInt();
        readArray(scanner, arr, i + 1);
    }
}
