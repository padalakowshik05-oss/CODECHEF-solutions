# Longest Substring with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s**, find the length of the longest substring with all distinct characters. 

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: "eksforg" is the longest substring with all distinct characters.

```

```
Input: s = "aaa"
Output: 1
Explanation: "a" is the longest substring with all distinct characters.

```

```
Input: s = "abcdefabcbb"
Output: 6
Explanation: The longest substring with all distinct characters is "abcdef", which has a length of 6.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T13:43:50.138Z  

```java
class Solution {
    public int longestUniqueSubstr(String s) {
        int l=0,r=0;
        int max_len=Integer.MIN_VALUE;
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

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1)