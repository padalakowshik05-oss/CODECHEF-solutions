class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        int r=0,l=0;
        int n=arr.length;
        int sum=0;
        ArrayList<Integer> ans=new ArrayList<>();
        while(r<n){
            sum+=arr[r];
            while(sum>target && l<=r){
                sum-=arr[l];
                l++;
            }
            if(sum==target && l<=r){
                ans.add(l+1);
                ans.add(r+1);
                return ans;
            }
            r++;
        }
        ans.add(-1);
        return ans;
        
    }
}
