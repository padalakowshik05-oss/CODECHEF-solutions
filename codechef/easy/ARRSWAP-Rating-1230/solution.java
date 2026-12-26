import java.util.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextLong();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            long[] b = new long[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextLong();
            }
            
            long[] c = new long[2 * n];
            System.arraycopy(a, 0, c, 0, n);
            System.arraycopy(b, 0, c, n, n);
            Arrays.sort(c);
            
            long result = Long.MAX_VALUE;
            for (int i = n - 1; i < 2 * n; i++) {
                result = Math.min(result, c[i] - c[i - n + 1]);
            }
            
            System.out.println(result);
        }
        
        sc.close();
    }
}