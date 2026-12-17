class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int s:nums)
            sum+=s; 
        int lftsum=0;
        for(int i=0;i<n;i++){
            if(lftsum==(sum-lftsum-nums[i]))
                return i;
            lftsum+=nums[i];
        }  
        return -1;
    }
}