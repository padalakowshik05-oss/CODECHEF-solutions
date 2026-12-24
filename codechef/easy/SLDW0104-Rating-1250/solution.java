class Solution {
    public int findMaxSubstring(String s) {
        int[] freq = new int[26];
        int l = 0;
        int maxLen = 0;

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            int idx = ch - 'a';
            int limit = idx + 1;

            freq[idx]++;
            while (freq[idx] > limit) {
                freq[s.charAt(l) - 'a']--;
                l++;
            }

            int currentLen = r - l + 1;
            if (currentLen > maxLen) {
                maxLen = currentLen;
            }
        }

        return maxLen;
    }
}