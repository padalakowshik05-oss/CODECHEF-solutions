# Largest Subarray with 0 Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** containing both positive and negative integers, the task is to find the length of the longest subarray with a sum equals to 0.

 **Note:** A subarray is a contiguous part of an array, formed by selecting one or more consecutive elements while maintaining their original order.

 **Examples:** 

```
Input: arr[] = [15, -2, 2, -8, 1, 7, 10, 23]
Output: 5
Explanation: The longest subarray with sum equals to 0 is [-2, 2, -8, 1, 7].
``` ```
Input: arr[] = [2, 10, 4]
Output: 0
Explanation: There is no subarray with a sum of 0.
``` ```
Input: arr[] = [1, 0, -4, 3, 1, 0]
Output: 5
Explanation: The longest subarray with sum equals to 0 is [0, -4, 3, 1, 0]
```

## Solution

**Language:** Java  
**Runtime:** 0.44 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T15:31:55.430Z  

```java
import java.util.HashMap;

class Solution {
    int maxLength(int arr[]) {
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        int sum = 0;
        int maxLen = 0;

        for (int r = 0; r < arr.length; r++) {
            sum += arr[r];

            if (sum == 0) {
                maxLen = Math.max(maxLen, r + 1);
            } else if (firstIndex.containsKey(sum)) {
                maxLen = Math.max(maxLen, r - firstIndex.get(sum));
            } else {
                firstIndex.put(sum, r);
            }
        }

        return maxLen;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-subarray-with-0-sum/1)