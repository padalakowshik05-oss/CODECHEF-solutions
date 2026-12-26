# MAXSEGM - Rating 1791

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Maximum Unique Segment

You are given 2 arrays **W** = (**W1**, **W2**,.., **WN**) and **C** = (**C1**, **C2**,.., **CN**) with **N** elements each. A range [l, r] is *unique* if all the elements **Cl**, **Cl+1**,.., **Cr** are unique (ie. no duplicates). The *sum* of the range is **Wl** +  **Wl+1** +... + **Wr**.

You want to find an *unique* range with the maximum *sum* possible, and output this sum.

### Input
- The first line of the input contains an integer **T**, denoting the number of test cases. The description of each testcase follows.
- The first line of each test case contains a single integer **N**, denoting the size of the arrays.
- The second line contains **N** space-separated integers : **C1**, **C2**,.., **CN**.
- The third line contains **N** space-separated integers : **W1**, **W2**,.., **WN**.
### Output

For each testcase, output a single integer in a new line, which should be the maximum possible *sum* of an *unique* range.

### Constraints
- **1** ≤  **T** ≤  **100** 
- **1** ≤  **N** ≤  **1000000** 
- **0** ≤  **Ci** <  **N** 
- **0** ≤  **Wi** ≤  **1000000000** 
- **1** ≤ Sum of **N** over all test cases ≤ **1000000** 
### Subtasks
- Subtask #1 (30 points): Sum of **N** over all test cases ≤ **10000** 
- Subtask #2 (70 points): Original constraints
### Sample 1:
Input
Output
```
1
5
0 1 2 0 2
5 6 7 8 2
```
```
21
```
### Explanation:

The range [2, 4] is an *unique* range because (1, 2, 0) has no duplicates. Its *sum* is 6 + 7 + 8 = 21. This is the maximum possible, and hence is the answer.

## Solution

**Language:** Java  
**Runtime:** 0.49 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T14:37:07.422Z  

```java
import java.util.*;
import java.io.*;
import java.util.function.*;
import java.util.regex.Pattern;
import java.math.*;

class CodeChef{
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine().trim();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return str;
        }
    }
    static class FastWriter {
        private final BufferedWriter bw;

        public FastWriter() {
            this.bw = new BufferedWriter(new OutputStreamWriter(System.out));
        }

        public void print(Object object) throws IOException {
            bw.append("").append(String.valueOf(object));
        }

        public void println(Object object) throws IOException {
            print(object);
            bw.append("\n");
        }

        public void close() throws IOException {
            bw.close();
        }
    }
    static FastReader in = new FastReader();
    static int [] ai(int n){
        int [] arr = new int [n];
        for(int i = 0; i<n; i++) arr[i] = in.nextInt();
        return arr;
    }

    static long [] al(int n){
        long [] arr = new long [n];
        for(int i = 0; i<n; i++) arr[i] = in.nextLong();
        return arr;
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static int aMax(int [] arr){
        int a = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++) a = Math.max(a, arr[i]);
        return a;
    }

    static int aMin(int [] arr){
        int a = Integer.MAX_VALUE;
        for(int i = 0; i<arr.length; i++) a = Math.min(a, arr[i]);
        return a;
    }

    static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    static int mod = (int) Math.pow(10, 9) + 7;

    static long lcm(long u, long v) {
        return (u / gcd(u, v)) * v;
    }

    static long sumOfNumbers(long start, long end, int mod){
        if(end < start) return 0;
        else if(end == start) return end;
        return (((end*(end+1))/2) - ((start*(start-1))/2)) %mod;
    }

    static class Pair<T, U>{

        T f;
        U s;
        public Pair(T first, U sec){
            this.f = first;
            this.s = sec;
        }
    }
    static BigInteger bigPow(long pow){
        BigInteger res = new BigInteger("1");
        BigInteger bBase = BigInteger.valueOf(2);
        while (pow > 0){
            if(pow%2 == 1){
                res = res.multiply(bBase);
            }
            bBase = bBase.pow(2);
            pow >>= 1;
        }
        return res;
    }

    static long pow(long a, long b){
        long res = 1;
        while(b > 0){
            if(b%2 == 1){
                res = (res * a%mod)%mod;
            }
            a = (a%mod*a%mod)%mod;
            b >>= 1;
        }
        return res%mod;
    }

    static long pow(long a, long b, long mod){
        long res = 1;
        while(b > 0){
            if(b%2 == 1){
                res = (res * a%mod)%mod;
            }
            a = (a%mod*a%mod)%mod;
            b >>= 1;
        }
        return res%mod;
    }

    static boolean isPerfectSquare(long n){
        long k = (long) Math.sqrt(n);
        return (k*k) == n;
    }

    public static List<Integer> findFirstNPrimes(int n) {
        List<Integer> primes = new ArrayList<>();
        int num = 2;

        while (primes.size() < n) {
            if (isPrime(num)) {
                primes.add(num);
            }
            num++;
        }

        return primes;
    }

    public static boolean isPrime(int n){
        boolean flag = true;
        for(int i = 2; i<=(int) Math.sqrt(n); i++){
            if(n%i == 0){
                flag = false;
                break;
            }
        }
        return flag;
    }

    public static void main (String[] args) throws java.lang.Exception {
        FastWriter out = new FastWriter();
        int t = in.nextInt();
        while(t-- > 0) {
            int n = in.nextInt();
            int [] arr = ai(n);
            int [] w = ai(n);
            boolean [] pre = new boolean[n];
            long max = 0;
            int left = 0, right = 0;
            long sum = 0;
            while (left < n && right < n){
                if(left == right){
                    sum += w[left];
                    pre[arr[left]] = true;
                } else if(pre[arr[right]]){
                    int temp = arr[right];
                    while (left < right && arr[left] != temp){
                        sum -= w[left];
                        pre[arr[left]] = false;
                        left++;
                    }
                    sum -= w[left];
                    left++;
                    sum += w[right];
                } else{
                    pre[arr[right]] = true;
                    sum += w[right];
                }
                right++;
                max = Math.max(max, sum);
            }
            System.out.println(max);
        }
        out.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MAXSEGM)