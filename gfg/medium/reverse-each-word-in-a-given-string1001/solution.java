class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        StringBuilder result = new StringBuilder(n);
        int i = 0;

        while (i < n) {
            while (i < n && s.charAt(i) == ' ') {
                i++;
            }
            if (i >= n) {
                break;
            }

            int start = i;
            while (i < n && s.charAt(i) != ' ') {
                i++;
            }

            if (result.length() > 0) {
                result.append(' ');
            }

            for (int j = i - 1; j >= start; j--) {
                result.append(s.charAt(j));
            }
        }

        return result.toString();
    }
}