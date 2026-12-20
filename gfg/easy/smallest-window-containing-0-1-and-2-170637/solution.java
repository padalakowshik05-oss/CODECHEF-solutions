class Solution {
    public int smallestSubstring(String s) {
        int n = s.length();
        int[] freq = new int[3];
        int left = 0;
        int ans = Integer.MAX_VALUE;
        int count = 0;
        for (int right = 0; right < n; right++) {
            int ch = s.charAt(right) - '0';
            freq[ch]++;
            if (freq[ch] == 1) count++;
            while (count == 3) {
                ans = Math.min(ans, right - left + 1);
                int c = s.charAt(left) - '0';
                freq[c]--;
                if (freq[c] == 0) count--;
                left++;
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}