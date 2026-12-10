import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static int isSubString(String s){
        int l=0,r=0;
        int max_len=Integer.MIN_VALUE;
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
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		System.out.println(isSubString(s));

	}
}
