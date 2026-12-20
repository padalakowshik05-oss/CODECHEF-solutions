# Find All Anagrams in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings `s` and `p`, return an array of all the start indices of `p`'s anagrams in `s`. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: s = "cbaebabacd", p = "abc"
Output: [0,6]
Explanation:
The substring with start index = 0 is "cba", which is an anagram of "abc".
The substring with start index = 6 is "bac", which is an anagram of "abc".

```

 **Example 2:** 

```
Input: s = "abab", p = "ab"
Output: [0,1,2]
Explanation:
The substring with start index = 0 is "ab", which is an anagram of "ab".
The substring with start index = 1 is "ba", which is an anagram of "ab".
The substring with start index = 2 is "ab", which is an anagram of "ab".

```

 

 **Constraints:** 

- `1 <= s.length, p.length <= 3 * 104`
- `s` and `p` consist of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 99.72%)  
**Memory:** 46.1 MB (beats 80.61%)  
**Submitted:** 2026-12-20T14:55:37.189Z  

```java
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) return ans;

        int[] freq = new int[26];

        for (char ch : p.toCharArray()) {
            freq[ch - 'a']++;
        }

        int left = 0;

        for (int right = 0; right < n; right++) {
            freq[s.charAt(right) - 'a']--;

            if (right - left + 1 > m) {
                freq[s.charAt(left) - 'a']++;
                left++;
            }

            if (right - left + 1 == m) {
                boolean valid = true;

                for (int i = 0; i < 26; i++) {
                    if (freq[i] != 0) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    ans.add(left);
                }
            }
        }

        return ans;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/find-all-anagrams-in-a-string/)