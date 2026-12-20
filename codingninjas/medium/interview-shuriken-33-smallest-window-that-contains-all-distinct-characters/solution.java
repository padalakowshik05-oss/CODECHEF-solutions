import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();
        boolean[] seen = new boolean[256];
        int distinct = 0;
        for (int i = 0; i < n; i++) {
            if (!seen[s.charAt(i)]) {
                seen[s.charAt(i)] = true;
                distinct++;
            }
        }
        int[] freq = new int[256];
        int left = 0;
        int count = 0;
        int minLen = n + 1;
        int start = 0;
        for (int right = 0; right < n; right++) {
            char ch = s.charAt(right);
            freq[ch]++;
            if (freq[ch] == 1) count++;
            while (count == distinct) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                char c = s.charAt(left);
                freq[c]--;
                if (freq[c] == 0) count--;
                left++;
            }
        }
        System.out.println(s.substring(start, start + minLen));
    }
}