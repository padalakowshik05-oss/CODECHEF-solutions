import java.util.*;
public class Solution {
    public static ArrayList<Integer> findAnagramsIndices(String str, int n, String ptr, int m) {
        ArrayList<Integer> ans = new ArrayList<>();
        int[] freq = new int[26];
        for (int i = 0; i < m; i++) freq[ptr.charAt(i) - 'A']++;
        int left = 0, count = m;
        for (int right = 0; right < n; right++) {
            int c = str.charAt(right) - 'A';
            if (freq[c] > 0) count--;
            freq[c]--;
            if (right - left + 1 > m) {
                int remove = str.charAt(left++) - 'A';
                if (freq[remove] >= 0) count++;
                freq[remove]++;
            }
            if (right - left + 1 == m && count == 0) ans.add(left);
        }
        return ans;
    }
}