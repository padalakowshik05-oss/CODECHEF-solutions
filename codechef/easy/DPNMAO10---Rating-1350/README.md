# DPNMAO10 - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Longest Unique Substring

You are given a string $S$. Your task is to find the length of the longest substring that does not contain any repeating characters.

 **NOTE:**  A substring is a contiguous sequence of characters within a string.

### Input Format
- The first and only line of input contains a single string $S$. The string consists of lowercase English letters, digits and symbols.
### Output Format
- Print a single integer representing the length of the longest substring without repeating characters.
### Constraints
- $1 \leq |S| \leq 10^5$
### Sample 1:
Input
Output

```
pwwkew
```

```
3
```

### Explanation:

The longest substring without repeating characters is "wke", with a length of 3.
Note that "pwke" is a subsequence and not a substring.

### Sample 2:
Input
Output

```
abcabcbb
```

```
3
```

### Explanation:

The longest substring without repeating characters is "abc", which has a length of 3.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T13:51:25.532Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static int isSubString(String s){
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
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		System.out.println(isSubString(s));

	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DPNMAO10)