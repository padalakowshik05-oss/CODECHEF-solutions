class Solution {
    public int countSubarray(int[] arr, int l, int r) {
        return countAtMost(arr, r) - countAtMost(arr, l - 1);
    }

    private int countAtMost(int[] arr, int k) {
        if (k < 0) {
            return 0;
        }
        int i = 0;
        long sum = 0;
        int count = 0;

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];
            while (sum > k) {
                sum -= arr[i];
                i++;
            }
            count += (j - i + 1);
        }

        return count;
    }
}