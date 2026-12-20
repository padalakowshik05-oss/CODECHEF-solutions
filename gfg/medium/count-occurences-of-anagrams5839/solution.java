class Solution {
    int search(String pat, String txt) {
        int[] freq = new int[26];
        for (char c : pat.toCharArray()) freq[c - 'a']++;
        int left = 0, count = pat.length(), ans = 0;
        for (int right = 0; right < txt.length(); right++) {
            int c = txt.charAt(right) - 'a';
            if (freq[c] > 0) count--;
            freq[c]--;
            if (right - left + 1 > pat.length()) {
                int remove = txt.charAt(left++) - 'a';
                if (freq[remove] >= 0) count++;
                freq[remove]++;
            }
            if (right - left + 1 == pat.length() && count == 0) ans++;
        }
        return ans;
    }
}