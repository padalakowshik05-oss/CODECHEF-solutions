import java.util.*;
import java.io.*;
public class Solution {
    public static int getLengthofLongestSubstring(String s, int k) {
        int[] freq = new int[26];
        int left = 0, distinct = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right) - 'a';
            if (freq[c]++ == 0) distinct++;
            while (distinct > k) {
                int x = s.charAt(left++) - 'a';
                if (--freq[x] == 0) distinct--;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}