import java.util.Scanner;

public class Main {
    public static long findMinSumSubarray(int n, int k, int[] arr) {
        int l=0,r=0;
        long sum=0;
        long min=Long.MAX_VALUE;
        while(r<n){
            sum+=arr[r];
            
            if(r-l+1==k){
                if(sum<min){
                    min=sum;
                }
                sum-=arr[l];
                l++;
            }
            r++;
        }
        return min;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();
        System.out.println(findMinSumSubarray(n, k, arr));
    }
}