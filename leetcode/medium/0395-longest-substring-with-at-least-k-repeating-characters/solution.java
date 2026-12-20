class Solution {
    public int longestSubstring(String s, int k) {
        int ans = 0;
        for (int target = 1; target <= 26; target++) {
            int[] freq = new int[26];
            int l = 0, r = 0, unique = 0, countK = 0;
            while (r < s.length()) {
                int c = s.charAt(r) - 'a';
                if (freq[c] == 0) unique++;
                freq[c]++;
                if (freq[c] == k) countK++;
                while (unique > target) {
                    int x = s.charAt(l++) - 'a';
                    if (freq[x] == k) countK--;
                    freq[x]--;
                    if (freq[x] == 0) unique--;
                }
                if (unique == target && unique == countK) {
                    ans = Math.max(ans, r - l + 1);
                }
                r++;
            }
        }
        return ans;
    }
}