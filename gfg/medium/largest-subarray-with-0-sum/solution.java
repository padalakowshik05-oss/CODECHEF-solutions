import java.util.HashMap;

class Solution {
    int maxLength(int arr[]) {
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        int sum = 0;
        int maxLen = 0;

        for (int r = 0; r < arr.length; r++) {
            sum += arr[r];

            if (sum == 0) {
                maxLen = Math.max(maxLen, r + 1);
            } else if (firstIndex.containsKey(sum)) {
                maxLen = Math.max(maxLen, r - firstIndex.get(sum));
            } else {
                firstIndex.put(sum, r);
            }
        }

        return maxLen;
    }
}