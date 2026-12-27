import java.util.HashSet;

class Solution {
    public boolean subArrayExists(int arr[]) {
        HashSet<Integer> prefixSums = new HashSet<>();
        int sum = 0;

        for (int x : arr) {
            sum += x;
            if (sum == 0 || prefixSums.contains(sum)) {
                return true;
            }
            prefixSums.add(sum);
        }

        return false;
    }
}