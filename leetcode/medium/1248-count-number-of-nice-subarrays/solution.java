class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        if (k < 0) {
            return 0;
        }

        int l = 0;
        int oddCount = 0;
        int count = 0;

        for (int r = 0; r < nums.length; r++) {
            if ((nums[r] & 1) == 1) {
                oddCount++;
            }

            while (oddCount > k) {
                if ((nums[l] & 1) == 1) {
                    oddCount--;
                }
                l++;
            }

            count += r - l + 1;
        }

        return count;
    }
}