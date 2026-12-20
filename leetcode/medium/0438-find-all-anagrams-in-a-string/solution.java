import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int n = s.length();
        int m = p.length();
        if (m > n) return ans;
        int[] freq = new int[26];
        for (char c : p.toCharArray()) {
            freq[c - 'a']++;
        }
        int left = 0;
        for (int right = 0; right < n; right++) {
        freq[s.charAt(right) - 'a']--;
            if (right - left + 1 > m) {
                freq[s.charAt(left) - 'a']++;
                left++;
            }
            if (right - left + 1 == m) {
                boolean flag = true;
                for (int i = 0; i < 26; i++) {
                    if (freq[i] != 0) {
                        flag = false;
                        break;
                    }
                }
                if (flag) {
                    ans.add(left);
                }
            }
        }

        return ans;
    }
}