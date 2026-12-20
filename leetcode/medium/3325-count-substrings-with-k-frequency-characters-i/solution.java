class Solution {
    public int numberOfSubstrings(String s, int k) {
        int n = s.length();
        int left = 0;
        int ans = 0;
        int[] freq = new int[26];
        int count = 0;
        for (int right = 0; right < n; right++) {
            int ch = s.charAt(right) - 'a';
            freq[ch]++;
            if (freq[ch] == k) count++;
            while (count > 0) {
                ans += n - right;
                int c = s.charAt(left) - 'a';
                if (freq[c] == k) count--;
                freq[c]--;
                left++;
            }
        }
        return ans;
    }
}
