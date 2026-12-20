# Longest Substring with At Least K Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s` and an integer `k`, return *the length of the longest substring of* `s` *such that the frequency of each character in this substring is greater than or equal to* `k`.

if no such substring exists, return 0.

 

Original
Java
 **Example 1:** 

```
Input: s = "aaabb", k = 3
Output: 3
Explanation: The longest substring is "aaa", as 'a' is repeated 3 times.

```

 **Example 2:** 

```
Input: s = "ababbc", k = 2
Output: 5
Explanation: The longest substring is "ababb", as 'a' is repeated 2 times and 'b' is repeated 3 times.

```

 

 **Constraints:** 

- `1 <= s.length <= 104`
- `s` consists of only lowercase English letters.
- `1 <= k <= 105`

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 57.29%)  
**Memory:** 42.5 MB (beats 59.87%)  
**Submitted:** 2026-12-20T15:27:44.142Z  

```java
class Solution {
    public int longestSubstring(String s, int k) {
        int ans = 0;
        for (int target = 1; target <= 26; target++) {
            int[] freq = new int[26];
            int l = 0, r = 0, unique = 0, countK = 0;
            while (r < s.length()) {
                int c = s.charAt(r) - 'a';
                if (freq[c] == 0) unique++;
                freq[c]++;
                if (freq[c] == k) countK++;
                while (unique > target) {
                    int x = s.charAt(l++) - 'a';
                    if (freq[x] == k) countK--;
                    freq[x]--;
                    if (freq[x] == 0) unique--;
                }
                if (unique == target && unique == countK) {
                    ans = Math.max(ans, r - l + 1);
                }
                r++;
            }
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/)