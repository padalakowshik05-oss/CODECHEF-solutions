# Substrings with K Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string **s** consisting of lowercase characters and an integer **k**, You have to count all possible **substrings** that have **exactly k distinct** characters.

 **Examples :** 

```
Input: s = "abc", k = 2
Output: 2
Explanation: Possible substrings are ["ab", "bc"]

``` ```
Input: s = "aba", k = 2
Output: 3
Explanation: Possible substrings are ["ab", "ba", "aba"]
``` ```
Input: s = "aa", k = 1
Output: 3
Explanation: Possible substrings are ["a", "a", "aa"]
```

## Solution

**Language:** Java  
**Runtime:** 0.75 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T15:31:12.604Z  

```java
class Solution {
    int countSubstr(String s, int k) {
        return atMostK(s, k) - atMostK(s, k - 1);
    }
    int atMostK(String s, int k) {
        if (k == 0) return 0;
        int[] freq = new int[26];
        int left = 0, distinct = 0;
        int ans = 0;
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right) - 'a';
            if (freq[c]++ == 0) distinct++;
            while (distinct > k) {
                int x = s.charAt(left++) - 'a';
                if (--freq[x] == 0) distinct--;
            }
            ans += right - left + 1;
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-number-of-substrings4528/1)