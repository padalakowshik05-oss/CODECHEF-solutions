class Solution {
    public int KOneSubstr(String s, int k) {
        if (k < 0) {
            return 0;
        }
        return (int) (atMost(s, k) - atMost(s, k - 1));
    }

    private long atMost(String s, int k) {
        if (k < 0) {
            return 0;
        }
        int l = 0;
        int cnt1 = 0;
        long total = 0;
        int n = s.length();

        for (int r = 0; r < n; r++) {
            if (s.charAt(r) == '1') {
                cnt1++;
            }
            while (cnt1 > k) {
                if (s.charAt(l) == '1') {
                    cnt1--;
                }
                l++;
            }
            total += (r - l + 1);
        }
        return total;
    }
}