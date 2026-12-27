import java.util.HashMap;

class Solution {
    public int exactlyK(int arr[], int k) {
        return atMostK(arr, k) - atMostK(arr, k - 1);
    }

    private int atMostK(int[] arr, int k) {
        if (k < 0) return 0;

        HashMap<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while (freq.size() > k) {
                int leftVal = arr[left];
                int updated = freq.get(leftVal) - 1;
                if (updated == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, updated);
                }
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}