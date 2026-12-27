# Subarrays with Sum in Range

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an integer array **arr[]** and two integers **l** and **r**, find the number of subarrays whose sum lies in the range [l, r] (inclusive).

A subarray is a contiguous sequence of elements within the array.

 **Examples:** 

```
Input: l = 3, r = 8, arr[] = [1, 4, 6]
Output: 3
Explanation: The subarrays are [1,4], [4] and [6]. Therefore answer for this test case is 3.

``` ```
Input: l = 4, r = 13, arr[] = [2, 3, 5, 8]
Output: 6
Explanation: The subarrays are [2, 3], [2, 3, 5], [3, 5], [5], [5, 8] and [8]. 
Therefore answer for this test case is 6.

```

## Solution

**Language:** Java  
**Runtime:** 0.5 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T15:13:21.088Z  

```java
class Solution {
    public int countSubarray(int[] arr, int l, int r) {
        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int k) {
        if (k < 0) {
            return 0;
        }
        int i = 0;
        long sum = 0;
        int count = 0;

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];
            while (sum > k) {
                sum -= arr[i];
                i++;
            }
            count += (j - i + 1);
        }

        return count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-the-number-of-subarrays/1)