public class Solution {
    public static int kDistinctChars(int k, String str) {
        int[] freq = new int[26];
        int left = 0, distinct = 0, maxLen = 0;
        for (int right = 0; right < str.length(); right++) {
            int c = str.charAt(right) - 'a';
            if (freq[c]++ == 0) distinct++;
            while (distinct > k) {
                int x = str.charAt(left++) - 'a';
                if (--freq[x] == 0) distinct--;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}