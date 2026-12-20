import java.util.*;
class Solution {
    public int longestKSubstr(String s, int k) {
        int max_len = -1;
        int l = 0, r = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        while (r < s.length()) {
            char ch = s.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            while (map.size() > k) {
                char left = s.charAt(l);
                map.put(left, map.get(left) - 1);
                if (map.get(left) == 0) map.remove(left);
                l++;
            }
            if (map.size() == k) {
                max_len = Math.max(max_len, r - l + 1);
            }
            r++;
        }
        return max_len;
    }
}