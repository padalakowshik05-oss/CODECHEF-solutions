# FAOCU - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Anagram Occurrences

You are given two strings $S$ and $P$, consisting only of lowercase English letters.

A substring of $S$ is considered a match if it is an **anagram** of $P$. Two strings are anagrams if they contain the same characters with the same frequencies, possibly in a different order.

For example, `bca` and `abc` are anagrams.

Find all starting indices of substrings of $S$ that are anagrams of $P$.

The indices are **0-based**.

### Input Format
- The first line contains the string $S$ — the string in which anagram occurrences are to be searched.
- The second line contains the string $P$ — the pattern whose anagrams are to be found in $S$.
### Output Format

Print all valid starting indices in **increasing order**, separated by spaces.

If no such index exists, print `-1`.

### Constraints
- $1 \le |S| \le 10^5$
- $1 \le |P| \le |S|$
- $S$ and $P$ contain only lowercase English letters.
### Sample 1:
Input
Output
```
cbaebabacd
abc
```
```
0 6
```
### Explanation:

The substring starting at index $0$ is `cba`, which is an anagram of `abc`.

The substring starting at index $6$ is `bac`, which is also an anagram of `abc`.

Therefore, the required starting indices are `0 6`.

### Sample 2:
Input
Output
```
xyzzyxzyxzyxzyxyz
xyz
```
```
0 3 4 5 6 7 8 9 10 11 12 14
```
### Explanation:

Each listed index marks the beginning of a substring of length $3$ containing exactly one `x`, one `y`, and one `z`.

Therefore, all those substrings are anagrams of `xyz`.

## Solution

**Language:** Java  
**Runtime:** 0.80 s  
**Memory:** N/A  
**Submitted:** 2026-12-20T15:26:26.217Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String p = sc.next();
        int[] freq = new int[26];
        for (char c : p.toCharArray()) freq[c - 'a']++;
        int left = 0, count = p.length();
        ArrayList<Integer> ans = new ArrayList<>();
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right) - 'a';
            if (freq[c] > 0) count--;
            freq[c]--;
            if (right - left + 1 > p.length()) {
                int remove = s.charAt(left++) - 'a';
                if (freq[remove] >= 0) count++;
                freq[remove]++;
            }
            if (right - left + 1 == p.length() && count == 0) {
                ans.add(left);
            }
        }
        if (ans.isEmpty()) {
            System.out.println(-1);
        } else {
            for (int i = 0; i < ans.size(); i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(ans.get(i));
            }
        }
    }
}


```

---

[View on CodeChef](https://www.codechef.com/problems/FAOCU)