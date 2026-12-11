
class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        int n = arr.length;
        int sum = 0;
        int min_len = Integer.MAX_VALUE;
        int l = 0, r = 0;

        while (r < n) {
            sum += arr[r];

            while (sum > x) {
                min_len = Math.min(min_len, r - l + 1);
                sum -= arr[l];
                l++;
            }

            r++;
        }

        return min_len == Integer.MAX_VALUE ? 0 : min_len;
    }
}
