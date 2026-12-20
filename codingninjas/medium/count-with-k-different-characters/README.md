# Count With K Different Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

# Count With K Different Characters
Moderate
0/80
Average time to solve is 15m
Contributed by
Yash
207 upvotes
Asked in companies
## Problem statement
Send feedback

You are given a string ***'str'** *of lowercase alphabets and an integer ***'k'*** .

Your task is to return the count all the possible substrings that have exactly 'k' distinct characters.

For example:

```
'str' = abcad and 'k' = 2. 

We can see that the substrings {ab, bc, ca, ad} are the only substrings with 2 distinct characters. 

Therefore, the answer will be 4.    

```
Detailed explanation (Input/output format, Notes, Images)
#### Sample Input 1 :
```
aacfssa    
3

```
#### Sample Output 1 :
```
5    

```
#### Explanation of The Sample Input 1:
```
Given 'str' = “aacfssa”. We can see that the substrings with only 3 distinct characters are {aacf, acf, cfs, cfss, fssa}. 

Therefore, the answer will be 5.

```
#### Sample Input 2 :
```
qffds
4

```
#### Sample Output 2 :
```
1

```
#### Constraints:
```
1 <= |str| <= 10^5
1 <= k <= 26

Time Limit: 1 second

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-20T15:15:14.685Z  

```java
import java.util.*;
public class Solution {
    public static int countSubStrings(String str, int k) {
        return atMostK(str, k) - atMostK(str, k - 1);
    }
    public static int atMostK(String s, int k) {
        if (k == 0) return 0;
        int n = s.length();
        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int ans = 0;
        for (int right = 0; right < n; right++) {
            int ch = s.charAt(right) - 'a';
            if (freq[ch] == 0) distinct++;
            freq[ch]++;
            while (distinct > k) {
                int c = s.charAt(left) - 'a';
                freq[c]--;
                if (freq[c] == 0) distinct--;
                left++;
            }
            ans += right - left + 1;
        }
        return ans;
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/count-with-k-different-characters_1214627?leftPanelTabValue=SUBMISSION)