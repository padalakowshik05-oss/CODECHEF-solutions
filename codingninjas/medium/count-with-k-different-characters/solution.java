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