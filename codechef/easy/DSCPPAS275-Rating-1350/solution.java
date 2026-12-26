import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static long countSubarrays(long[] arr) {
        int n = arr.length;
        long count = 0;
        Map<Long, Integer> frequency = new HashMap<>();
        int left = 0; // Left pointer for the sliding window

        for (int right = 0; right < n; right++) {
            // Include the current element in the frequency map
            frequency.put(arr[right], frequency.getOrDefault(arr[right], 0) + 1);

            // Check if we have all three elements (0, 1, 2)
            while (frequency.size() == 3) {
                // Count all subarrays from left to right
                count += (n - right); // All subarrays ending at 'right' with 'left' fixed
                
                // Move the left pointer to reduce the window size
                frequency.put(arr[left], frequency.get(arr[left]) - 1);
                if (frequency.get(arr[left]) == 0) {
                    frequency.remove(arr[left]);
                }
                left++;
            }
        }
        
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();

        long[] arr = new long[(int)n];
        for (long i = 0; i < n; i++) {
            arr[(int)i] = scanner.nextLong();
        }

        System.out.println(countSubarrays(arr));

        scanner.close();
    }
}