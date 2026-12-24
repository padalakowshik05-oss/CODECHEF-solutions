import java.util.HashSet;

class Solution {
    public int longestUniqueSubstring(String s) {
        int n = s.length();
        int l = 0, r = 0;
        int max = 0;
        HashSet<Character> set = new HashSet<>();

        while (r < n) {
            char ch = s.charAt(r);
            while (set.contains(ch)) {
                set.remove(s.charAt(l));
                l++;
            }
            set.add(ch);
            max = Math.max(max, r - l + 1);
            r++;
        }

        return max;
    }
}