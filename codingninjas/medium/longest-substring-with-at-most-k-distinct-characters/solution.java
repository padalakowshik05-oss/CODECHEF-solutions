import java.util.*;
public class Solution {
    public static int kDistinctChars(int k, String str) {
        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int ans = 0;
        for (int right = 0; right < str.length(); right++) {
            int ch = str.charAt(right) - 'a';
            if (freq[ch] == 0) distinct++;
            freq[ch]++;
            while (distinct > k) {
                int c = str.charAt(left) - 'a';
                freq[c]--;
                if (freq[c] == 0) distinct--;
                left++;
            }
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}