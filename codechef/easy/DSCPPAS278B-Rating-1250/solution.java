import java.util.Scanner;

public class Main {
    public static long maxSumKElements(long[] arr, int k) {
        int n = arr.length;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += arr[i];
        }

        if (k == n) {
            return totalSum;
        }

        int windowSize = n - k;
        int l = 0;
        long windowSum = 0;
        long minWindowSum = Long.MAX_VALUE;

        for (int r = 0; r < n; r++) {
            windowSum += arr[r];

            if (r - l + 1 == windowSize) {
                if (windowSum < minWindowSum) {
                    minWindowSum = windowSum;
                }
                windowSum -= arr[l];
                l++;
            }
        }

        return totalSum - minWindowSum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextLong();
        }
        System.out.println(maxSumKElements(arr, k));
    }
}