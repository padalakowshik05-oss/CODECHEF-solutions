# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the  **longest**   **substring**  without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- 0 <= s.length <= 105
- s consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 66 ms (beats 50.60%)  
**Memory:** 47.2 MB (beats 87.33%)  
**Submitted:** 2026-12-10T13:58:27.693Z  

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,r=0;
		int max_len=0;
		HashSet<Character> set=new HashSet<>();
		while(r<s.length()){
			char ch=s.charAt(r);
			while(set.contains(ch)){
				set.remove(s.charAt(l));
				l++;
			}
			set.add(ch);
			max_len=Math.max(max_len,r-l+1);
			r++;
		}
		return max_len;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)