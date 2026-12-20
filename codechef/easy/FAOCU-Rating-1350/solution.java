import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String p = sc.next();
        int[] freq = new int[26];
        for (char c : p.toCharArray()) freq[c - 'a']++;
        int left = 0, count = p.length();
        ArrayList<Integer> ans = new ArrayList<>();
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right) - 'a';
            if (freq[c] > 0) count--;
            freq[c]--;
            if (right - left + 1 > p.length()) {
                int remove = s.charAt(left++) - 'a';
                if (freq[remove] >= 0) count++;
                freq[remove]++;
            }
            if (right - left + 1 == p.length() && count == 0) {
                ans.add(left);
            }
        }
        if (ans.isEmpty()) {
            System.out.println(-1);
        } else {
            for (int i = 0; i < ans.size(); i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(ans.get(i));
            }
        }
    }
}

