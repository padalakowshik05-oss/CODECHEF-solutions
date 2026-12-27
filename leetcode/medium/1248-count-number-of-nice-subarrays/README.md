# Count Number of Nice Subarrays

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` and an integer `k`. A continuous subarray is called **nice** if there are `k` odd numbers on it.

Return *the number of **nice** sub-arrays*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,2,1,1], k = 3
Output: 2
Explanation: The only sub-arrays with 3 odd numbers are [1,1,2,1] and [1,2,1,1].

```

 **Example 2:** 

```
Input: nums = [2,4,6], k = 1
Output: 0
Explanation: There are no odd numbers in the array.

```

 **Example 3:** 

```
Input: nums = [2,2,2,1,2,2,1,2,2,2], k = 2
Output: 16

```

 

 **Constraints:** 

- `1 <= nums.length <= 50000`
- `1 <= nums[i] <= 10^5`
- `1 <= k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 11 ms (beats 78.52%)  
**Memory:** 59.2 MB (beats 36.56%)  
**Submitted:** 2026-12-27T15:17:55.389Z  

```java
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        if (k < 0) {
            return 0;
        }

        int l = 0;
        int oddCount = 0;
        int count = 0;

        for (int r = 0; r < nums.length; r++) {
            if ((nums[r] & 1) == 1) {
                oddCount++;
            }

            while (oddCount > k) {
                if ((nums[l] & 1) == 1) {
                    oddCount--;
                }
                l++;
            }

            count += r - l + 1;
        }

        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-number-of-nice-subarrays/)