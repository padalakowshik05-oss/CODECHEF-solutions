class Solution {
    public int substrCount(String s, int k) {
        int n = s.length();
        if (k > n) return 0;

        int[] freq = new int[26];
        int distinct = 0;
        int cnt = 0;
        int l = 0;

        for (int r = 0; r < n; r++) {
            int inIdx = s.charAt(r) - 'a';
            if (freq[inIdx] == 0) {
                distinct++;
            }
            freq[inIdx]++;

            if (r - l + 1 > k) {
                int outIdx = s.charAt(l) - 'a';
                freq[outIdx]--;
                if (freq[outIdx] == 0) {
                    distinct--;
                }
                l++;
            }

            if (r - l + 1 == k && distinct == k - 1) {
                cnt++;
            }
        }

        return cnt;
    }
}