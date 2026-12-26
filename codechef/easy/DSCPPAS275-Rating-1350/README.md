# DSCPPAS275 - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Subarray with 0, 1, 2

You are given an array $arr$ consisting of only the integers $0$, $1$, and $2$. Your task is to find the number of contiguous subarrays that contain at least one occurrence of each integer (0, 1, and 2).

### Input Format
- The first line contains one integer $n$, the size of the array. - Next line contains $n$ integers $arr[0],arr[1]...arr[n]$, representing the elements of the array.
### Output Format
- Print the count of all subarrays that contains at least one occurrence of each integer $(0, 1, 2)$.
### Constraints
- $1 \leq n \leq 10^5$
- $0 \leq arr[i] \leq 2$
### Sample 1:
Input
Output
```
4
0 1 2 0

```
```
3
```
### Explanation:

The subarrays are: [0, 1, 2], [0, 1, 2, 0], [1, 2, 0] Each subarray contains at least one 0, 1, 2.

### Sample 2:
Input
Output
```
4
1 2 1 2

```
```
0
```
### Explanation:

There is no subarray such that each contains all three elements. so the answer is 0.

## Solution

**Language:** Java  
**Runtime:** 0.48 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T14:36:36.643Z  

```java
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
```

---

[View on CodeChef](https://www.codechef.com/problems/DSCPPAS275)