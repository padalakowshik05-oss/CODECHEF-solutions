# Count Substrings With K 1's

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary string **s** and an integer **k**, return the number of substrings of s that contain exactly **k ones**.

 **Examples:** 

```
Input: s = "10010", k = 1
Output: 9
Explanation: The 9 substrings containing one 1 are, "1", "10", "100", "001", "01", "1", "10", "0010" and "010".

``` ```
Input: s = 111, k = 2 
Output: 2 
Explanation: The 2 substrings containing two 1 are "11", "11".
```

## Solution

**Language:** Java  
**Runtime:** 0.21 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T08:32:05.861Z  

```java
class Solution {
    public int KOneSubstr(String s, int k) {
        if (k < 0) {
            return 0;
        }
        return (int) (atMost(s, k) - atMost(s, k - 1));
    }

    private long atMost(String s, int k) {
        if (k < 0) {
            return 0;
        }
        int l = 0;
        int cnt1 = 0;
        long total = 0;
        int n = s.length();

        for (int r = 0; r < n; r++) {
            if (s.charAt(r) == '1') {
                cnt1++;
            }
            while (cnt1 > k) {
                if (s.charAt(l) == '1') {
                    cnt1--;
                }
                l++;
            }
            total += (r - l + 1);
        }
        return total;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-of-substrings-containing-k-ones2304/1)