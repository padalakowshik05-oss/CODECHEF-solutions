
import java.util.*;

class Solution {
    public int longestSubarray(int[] arr, int k) {
        int n = arr.length;
        int sum = 0;
        int max_len = 0;

        HashMap<Integer, Integer> mp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            if (sum == k) {
                max_len = Math.max(max_len, i + 1);
            }

            int diff = sum - k;

            if (mp.containsKey(diff)) {
                int len = i - mp.get(diff);
                max_len = Math.max(max_len, len);
            }

            if (!mp.containsKey(sum)) {
                mp.put(sum, i);
            }
        }

        return max_len;
    }
}
