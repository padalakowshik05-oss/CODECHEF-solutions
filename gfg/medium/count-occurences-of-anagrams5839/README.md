# Count Occurences of Anagrams

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a word **pat**  and a text **txt**. Return the count of the occurrences of anagrams of the word in the text.

 **Example 1:** 

```
Input: txt = "forxxorfxdofr", pat = "for"
Output: 3
Explanation: for, orf and ofr appears in the txt, hence answer is 3.

``` ```
Input: txt = "aabaabaa", pat = "aaba"
Output: 4
Explanation: aaba is present 4 times in txt.

```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T15:24:41.889Z  

```java
class Solution {
    int search(String pat, String txt) {
        int[] freq = new int[26];
        for (char c : pat.toCharArray()) freq[c - 'a']++;
        int left = 0, count = pat.length(), ans = 0;
        for (int right = 0; right < txt.length(); right++) {
            int c = txt.charAt(right) - 'a';
            if (freq[c] > 0) count--;
            freq[c]--;
            if (right - left + 1 > pat.length()) {
                int remove = txt.charAt(left++) - 'a';
                if (freq[remove] >= 0) count++;
                freq[remove]++;
            }
            if (right - left + 1 == pat.length() && count == 0) ans++;
        }
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-occurences-of-anagrams5839/1)