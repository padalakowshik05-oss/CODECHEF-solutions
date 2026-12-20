# Smallest Window With 0, 1 and 2

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s** consisting only of the characters ' **0'**, ' **1'** and ' **2'**, determine the length of the smallest substring that contains all three characters at least once.

If no such substring exists, return **-1**.

 **Examples :** 

```
Input: s = "10212"
Output: 3
Explanation: The substring "102" is the shortest substring that contains all three characters '0', '1', and '2', so the answer is 3.
``` ```
Input: s = "12121"
Output: -1
Explanation: The character '0' is not present in the string, so no substring can contain all three characters '0', '1', and '2'. Hence, the answer is -1.
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T15:20:17.292Z  

```java
class Solution {
    public int smallestSubstring(String s) {
        int n = s.length();
        int[] freq = new int[3];
        int left = 0;
        int ans = Integer.MAX_VALUE;
        int count = 0;
        for (int right = 0; right < n; right++) {
            int ch = s.charAt(right) - '0';
            freq[ch]++;
            if (freq[ch] == 1) count++;
            while (count == 3) {
                ans = Math.min(ans, right - left + 1);
                int c = s.charAt(left) - '0';
                freq[c]--;
                if (freq[c] == 0) count--;
                left++;
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-window-containing-0-1-and-2--170637/1)