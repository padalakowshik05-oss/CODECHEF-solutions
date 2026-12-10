class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,r=0;
		int max_len=0;
		HashSet<Character> set=new HashSet<>();
		while(r<s.length()){
			char ch=s.charAt(r);
			while(set.contains(ch)){
				set.remove(s.charAt(l));
				l++;
			}
			set.add(ch);
			max_len=Math.max(max_len,r-l+1);
			r++;
		}
		return max_len;
    }
}