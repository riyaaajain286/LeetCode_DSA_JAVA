class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int zeroCount=0;
        int l=0;
        int maxLen=Integer.MIN_VALUE;
        for(int r=0;r<n;r++){
            if(nums[r]==0)
               zeroCount++;
            while(zeroCount>k){
                if(nums[l]==0)
                   zeroCount--;
                l++;
            }
            maxLen=Math.max(maxLen,r-l+1);
        }
        return maxLen;
    }
}