import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static int greatRun(int a[],int n,int k){
        int l=0,r=0;
        int sum=0;
        int max=Integer.MIN_VALUE;
        while(r<n){
            sum+=a[r];
            
            if(r-l+1==k){
                if(sum>max){
                    max=sum;
                }
                sum-=a[l];
                l++;
            }
            r++;
        }
        return max;
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int k=sc.nextInt();
		    int[] a=new int[n];
		    for(int i=0;i<n;i++){
		        a[i]=sc.nextInt();
		    }
		    System.out.println(greatRun(a,n,k));
		}

	}
}
