# K Length Substrings With k-1 Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string **s** consisting only lowercase alphabets and an integer **k**. Find the count of all substrings of length **k** which have exactly **k-1** distinct characters.

 **Examples:** 

```
Input: s = "abcc", k = 2
Output: 1
Explanation: Possible substring of length k = 2 are,
ab : 2 distinct characters
bc : 2 distinct characters
cc : 1 distinct characters
Only one valid substring so, count is equal to 1.
``` ```
Input: "aabab", k = 3
Output: 3
Explanation: Possible substring of length k = 3 are, 
aab : 2 distinct charcters
aba : 2 distinct characters
bab : 2 distinct characters
All these substring are valid so, the total count is equal to 3.
```

 **Constrains:** 1 ≤ s.size() ≤ 105 2 ≤ k ≤ 27

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T08:22:03.559Z  

```java
class Solution {
    public int substrCount(String s, int k) {
        int n = s.length();
        if (k > n) return 0;

        int[] freq = new int[26];
        int distinct = 0;
        int cnt = 0;
        int l = 0;

        for (int r = 0; r < n; r++) {
            int inIdx = s.charAt(r) - 'a';
            if (freq[inIdx] == 0) {
                distinct++;
            }
            freq[inIdx]++;

            if (r - l + 1 > k) {
                int outIdx = s.charAt(l) - 'a';
                freq[outIdx]--;
                if (freq[outIdx] == 0) {
                    distinct--;
                }
                l++;
            }

            if (r - l + 1 == k && distinct == k - 1) {
                cnt++;
            }
        }

        return cnt;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/substrings-of-length-k-with-k-1-distinct-elements/1)