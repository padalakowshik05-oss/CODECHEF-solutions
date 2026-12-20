import java.util.*;
public class Solution {
    public static String smallestWindow(String s, String x) {
        int[] freq = new int[256];
        for (char c : x.toCharArray()) freq[c]++;
        int left = 0, start = 0, minLen = Integer.MAX_VALUE, count = x.length();
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (freq[ch] > 0) count--;
            freq[ch]--;
            while (count == 0) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                char c = s.charAt(left++);
                freq[c]++;
                if (freq[c] > 0) count++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}