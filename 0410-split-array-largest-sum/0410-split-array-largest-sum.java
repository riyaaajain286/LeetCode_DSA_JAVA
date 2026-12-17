class Solution {
    // Same as Painters Partition of BS onAnswer
    public int splitArray(int[] nums, int k) {
        int n=nums.length;
        int low=0,high=0;
        for(int j:nums){
            low=Math.max(low,j);
            high+=j;
        }
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(n,nums,k,mid)){
                ans=mid;
                //search left for better min answer
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
    private static boolean isPossible(int n,int[] nums,int k,int maxAllowedSum){
        int subarray=1;
        int sum=0;
        for(int i=0;i<n;i++){
            if(sum+(nums[i])<=maxAllowedSum){
                sum+=nums[i];   
            }
            else{
                subarray++;
                sum=nums[i];
            }
        }
        return subarray<=k;
    }
}